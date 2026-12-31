package com.csemomin.fixedassets.depreciation;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record CreateRunRequest(@Min(2000) int year, @Min(1) @Max(12) int month) {
}
