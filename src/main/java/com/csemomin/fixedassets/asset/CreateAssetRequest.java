package com.csemomin.fixedassets.asset;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CreateAssetRequest(
		@NotBlank String code,
		@NotBlank String name,
		@Min(1) long costMinor,
		@Min(0) long residualMinor,
		@Min(1) int usefulLifeMonths,
		@NotNull LocalDate acquiredOn) {
}
