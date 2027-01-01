package com.csemomin.fixedassets.depreciation;

import com.csemomin.fixedassets.api.ApiException;
import com.csemomin.fixedassets.asset.Asset;
import com.csemomin.fixedassets.asset.AssetRepository;
import com.csemomin.fixedassets.domain.StraightLineDepreciation;
import com.csemomin.fixedassets.journal.JournalEntry;
import com.csemomin.fixedassets.journal.JournalEntryRepository;
import com.csemomin.fixedassets.journal.JournalLine;
import com.csemomin.fixedassets.journal.JournalLineRepository;
import java.time.Instant;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepreciationService {

	static final String EXPENSE_ACCOUNT = "6100";
	static final String ACCUMULATED_ACCOUNT = "1590";

	private final AssetRepository assets;
	private final DepreciationRunRepository runs;
	private final DepreciationLineRepository lines;
	private final JournalEntryRepository journals;
	private final JournalLineRepository journalLines;

	public DepreciationService(
			AssetRepository assets,
			DepreciationRunRepository runs,
			DepreciationLineRepository lines,
			JournalEntryRepository journals,
			JournalLineRepository journalLines) {
		this.assets = assets;
		this.runs = runs;
		this.lines = lines;
		this.journals = journals;
		this.journalLines = journalLines;
	}

	@Transactional
	public RunResponse post(CreateRunRequest request) {
		if (runs.findByPeriodYearAndPeriodMonth(request.year(), request.month()).isPresent()) {
			throw new ApiException(HttpStatus.CONFLICT, "This month is already depreciated");
		}

		YearMonth period = YearMonth.of(request.year(), request.month());
		DepreciationRun run = claimMonth(request);
		List<DepreciationLine> posted = new ArrayList<>();

		for (Asset asset : assets.findAllByOrderByCodeAsc()) {
			int monthIndex = monthIndex(asset, period);
			if (monthIndex < 1) {
				continue;
			}
			long amount = StraightLineDepreciation.monthlyAmount(
					asset.getCostMinor(),
					asset.getResidualMinor(),
					asset.getUsefulLifeMonths(),
					monthIndex);
			if (amount == 0) {
				continue;
			}
			posted.add(lines.save(new DepreciationLine(UUID.randomUUID(), run.getId(), asset.getId(), monthIndex, amount)));
		}

		long total = posted.stream().mapToLong(DepreciationLine::getAmountMinor).sum();
		JournalEntry entry = journals.save(new JournalEntry(
				UUID.randomUUID(),
				run.getId(),
				"Depreciation " + request.year() + "-" + String.format("%02d", request.month())));
		if (total > 0) {
			journalLines.save(new JournalLine(UUID.randomUUID(), entry.getId(), EXPENSE_ACCOUNT, total, 0));
			journalLines.save(new JournalLine(UUID.randomUUID(), entry.getId(), ACCUMULATED_ACCOUNT, 0, total));
		}

		return toResponse(run, posted, journalLines.findByEntryId(entry.getId()));
	}

	@Transactional(readOnly = true)
	public RunResponse get(UUID id) {
		DepreciationRun run = runs.findById(id)
				.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Depreciation run not found"));
		JournalEntry entry = journals.findByRunId(run.getId())
				.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Journal not found"));
		return toResponse(run, lines.findByRunId(run.getId()), journalLines.findByEntryId(entry.getId()));
	}

	/** Writes the run at once, so a parallel request for the same month fails here on the unique key. */
	private DepreciationRun claimMonth(CreateRunRequest request) {
		try {
			return runs.saveAndFlush(
					new DepreciationRun(UUID.randomUUID(), request.year(), request.month(), Instant.now()));
		} catch (DataIntegrityViolationException ex) {
			throw new ApiException(HttpStatus.CONFLICT, "This month is already depreciated");
		}
	}

	private static int monthIndex(Asset asset, YearMonth period) {
		YearMonth acquired = YearMonth.from(asset.getAcquiredOn());
		if (period.isBefore(acquired)) {
			return 0;
		}
		long months = acquired.until(period, java.time.temporal.ChronoUnit.MONTHS) + 1;
		if (months > asset.getUsefulLifeMonths()) {
			return 0;
		}
		return (int) months;
	}

	private static RunResponse toResponse(DepreciationRun run, List<DepreciationLine> posted, List<JournalLine> journal) {
		long total = posted.stream().mapToLong(DepreciationLine::getAmountMinor).sum();
		return new RunResponse(
				run.getId(),
				run.getPeriodYear(),
				run.getPeriodMonth(),
				run.getPostedAt(),
				total,
				posted.stream()
						.map(line -> new RunResponse.LineResponse(line.getAssetId(), line.getMonthIndex(), line.getAmountMinor()))
						.toList(),
				journal.stream().map(RunResponse.JournalLineResponse::from).toList());
	}
}
