package com.csemomin.fixedassets.domain;

public final class StraightLineDepreciation {

	private StraightLineDepreciation() {
	}

	public static long monthlyAmount(long costMinor, long residualMinor, int usefulLifeMonths, int monthIndex) {
		if (usefulLifeMonths < 1) {
			throw new IllegalArgumentException("usefulLifeMonths must be at least 1");
		}
		if (monthIndex < 1 || monthIndex > usefulLifeMonths) {
			return 0;
		}
		if (residualMinor < 0 || costMinor < residualMinor) {
			throw new IllegalArgumentException("cost must be at least the residual value");
		}
		long depreciable = costMinor - residualMinor;
		long base = depreciable / usefulLifeMonths;
		long remainder = depreciable % usefulLifeMonths;
		return monthIndex <= remainder ? base + 1 : base;
	}
}
