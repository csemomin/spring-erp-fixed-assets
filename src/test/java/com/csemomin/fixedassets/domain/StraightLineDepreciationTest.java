package com.csemomin.fixedassets.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StraightLineDepreciationTest {

	@Test
	void remainderIsSpreadOverTheFirstMonths() {
		long first = StraightLineDepreciation.monthlyAmount(25000001, 1, 48, 1);
		long later = StraightLineDepreciation.monthlyAmount(25000001, 1, 48, 48);
		assertEquals(520834, first);
		assertEquals(520833, later);
	}

	@Test
	void monthsStayInMinorUnitsAndAddUpToTheDepreciableAmount() {
		long total = 0;
		for (int month = 1; month <= 36; month++) {
			total += StraightLineDepreciation.monthlyAmount(12000000, 0, 36, month);
		}
		assertEquals(12000000, total);
	}

	@Test
	void aMonthOutsideUsefulLifeIsZero() {
		assertEquals(0, StraightLineDepreciation.monthlyAmount(12000000, 0, 36, 37));
	}

	@Test
	void residualCannotExceedCost() {
		assertThrows(IllegalArgumentException.class, () -> StraightLineDepreciation.monthlyAmount(100, 101, 12, 1));
	}
}
