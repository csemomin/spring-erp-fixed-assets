package com.csemomin.fixedassets.asset;

import java.time.LocalDate;
import java.util.UUID;

public record AssetResponse(
		UUID id,
		String code,
		String name,
		long costMinor,
		long residualMinor,
		int usefulLifeMonths,
		LocalDate acquiredOn) {

	static AssetResponse from(Asset asset) {
		return new AssetResponse(
				asset.getId(),
				asset.getCode(),
				asset.getName(),
				asset.getCostMinor(),
				asset.getResidualMinor(),
				asset.getUsefulLifeMonths(),
				asset.getAcquiredOn());
	}
}
