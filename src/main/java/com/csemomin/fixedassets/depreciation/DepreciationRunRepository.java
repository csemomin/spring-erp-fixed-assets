package com.csemomin.fixedassets.depreciation;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepreciationRunRepository extends JpaRepository<DepreciationRun, UUID> {

	Optional<DepreciationRun> findByPeriodYearAndPeriodMonth(int periodYear, int periodMonth);
}
