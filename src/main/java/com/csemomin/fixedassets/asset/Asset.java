package com.csemomin.fixedassets.asset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "assets")
public class Asset {

	@Id
	private UUID id;

	@Column(nullable = false, unique = true)
	private String code;

	@Column(nullable = false)
	private String name;

	@Column(name = "cost_minor", nullable = false)
	private long costMinor;

	@Column(name = "residual_minor", nullable = false)
	private long residualMinor;

	@Column(name = "useful_life_months", nullable = false)
	private int usefulLifeMonths;

	@Column(name = "acquired_on", nullable = false)
	private LocalDate acquiredOn;

	protected Asset() {
	}

	public Asset(UUID id, String code, String name, long costMinor, long residualMinor, int usefulLifeMonths, LocalDate acquiredOn) {
		this.id = id;
		this.code = code;
		this.name = name;
		this.costMinor = costMinor;
		this.residualMinor = residualMinor;
		this.usefulLifeMonths = usefulLifeMonths;
		this.acquiredOn = acquiredOn;
	}

	public UUID getId() {
		return id;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public long getCostMinor() {
		return costMinor;
	}

	public long getResidualMinor() {
		return residualMinor;
	}

	public int getUsefulLifeMonths() {
		return usefulLifeMonths;
	}

	public LocalDate getAcquiredOn() {
		return acquiredOn;
	}
}
