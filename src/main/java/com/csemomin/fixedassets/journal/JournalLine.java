package com.csemomin.fixedassets.journal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "journal_lines")
public class JournalLine {

	@Id
	private UUID id;

	@Column(name = "entry_id", nullable = false)
	private UUID entryId;

	@Column(name = "account_code", nullable = false)
	private String accountCode;

	@Column(name = "debit_minor", nullable = false)
	private long debitMinor;

	@Column(name = "credit_minor", nullable = false)
	private long creditMinor;

	protected JournalLine() {
	}

	public JournalLine(UUID id, UUID entryId, String accountCode, long debitMinor, long creditMinor) {
		this.id = id;
		this.entryId = entryId;
		this.accountCode = accountCode;
		this.debitMinor = debitMinor;
		this.creditMinor = creditMinor;
	}

	public UUID getId() {
		return id;
	}

	public UUID getEntryId() {
		return entryId;
	}

	public String getAccountCode() {
		return accountCode;
	}

	public long getDebitMinor() {
		return debitMinor;
	}

	public long getCreditMinor() {
		return creditMinor;
	}
}
