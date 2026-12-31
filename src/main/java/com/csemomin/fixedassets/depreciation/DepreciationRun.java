package com.csemomin.fixedassets.depreciation;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "depreciation_runs")
public class DepreciationRun {

	@Id
	private UUID id;

	@Column(name = "period_year", nullable = false)
	private int periodYear;

	@Column(name = "period_month", nullable = false)
	private int periodMonth;

	@Column(name = "posted_at", nullable = false)
	private Instant postedAt;

	protected DepreciationRun() {
	}

	public DepreciationRun(UUID id, int periodYear, int periodMonth, Instant postedAt) {
		this.id = id;
		this.periodYear = periodYear;
		this.periodMonth = periodMonth;
		this.postedAt = postedAt;
	}

	public UUID getId() {
		return id;
	}

	public int getPeriodYear() {
		return periodYear;
	}

	public int getPeriodMonth() {
		return periodMonth;
	}

	public Instant getPostedAt() {
		return postedAt;
	}
}
