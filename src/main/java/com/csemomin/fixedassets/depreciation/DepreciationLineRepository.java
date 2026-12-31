package com.csemomin.fixedassets.depreciation;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepreciationLineRepository extends JpaRepository<DepreciationLine, UUID> {

	List<DepreciationLine> findByRunId(UUID runId);
}
