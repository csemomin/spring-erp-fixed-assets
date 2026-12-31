package com.csemomin.fixedassets.depreciation;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "depreciation_lines")
public class DepreciationLine {

	@Id
	private UUID id;

	@Column(name = "run_id", nullable = false)
	private UUID runId;

	@Column(name = "asset_id", nullable = false)
	private UUID assetId;

	@Column(name = "month_index", nullable = false)
	private int monthIndex;

	@Column(name = "amount_minor", nullable = false)
	private long amountMinor;

	protected DepreciationLine() {
	}

	public DepreciationLine(UUID id, UUID runId, UUID assetId, int monthIndex, long amountMinor) {
		this.id = id;
		this.runId = runId;
		this.assetId = assetId;
		this.monthIndex = monthIndex;
		this.amountMinor = amountMinor;
	}

	public UUID getId() {
		return id;
	}

	public UUID getRunId() {
		return runId;
	}

	public UUID getAssetId() {
		return assetId;
	}

	public int getMonthIndex() {
		return monthIndex;
	}

	public long getAmountMinor() {
		return amountMinor;
	}
}
