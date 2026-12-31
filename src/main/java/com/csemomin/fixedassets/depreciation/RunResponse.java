package com.csemomin.fixedassets.depreciation;

import com.csemomin.fixedassets.journal.JournalLine;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record RunResponse(
		UUID id,
		int year,
		int month,
		Instant postedAt,
		long totalMinor,
		List<LineResponse> lines,
		List<JournalLineResponse> journal) {

	public record LineResponse(UUID assetId, int monthIndex, long amountMinor) {
	}

	public record JournalLineResponse(String accountCode, long debitMinor, long creditMinor) {
		static JournalLineResponse from(JournalLine line) {
			return new JournalLineResponse(line.getAccountCode(), line.getDebitMinor(), line.getCreditMinor());
		}
	}
}
