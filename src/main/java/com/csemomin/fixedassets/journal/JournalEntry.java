package com.csemomin.fixedassets.journal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "journal_entries")
public class JournalEntry {

	@Id
	private UUID id;

	@Column(name = "run_id", nullable = false, unique = true)
	private UUID runId;

	@Column(nullable = false)
	private String memo;

	protected JournalEntry() {
	}

	public JournalEntry(UUID id, UUID runId, String memo) {
		this.id = id;
		this.runId = runId;
		this.memo = memo;
	}

	public UUID getId() {
		return id;
	}

	public UUID getRunId() {
		return runId;
	}

	public String getMemo() {
		return memo;
	}
}
