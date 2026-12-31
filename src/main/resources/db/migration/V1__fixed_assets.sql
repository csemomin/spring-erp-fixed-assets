CREATE TABLE assets (
    id UUID PRIMARY KEY,
    code VARCHAR(32) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    cost_minor BIGINT NOT NULL CHECK (cost_minor > 0),
    residual_minor BIGINT NOT NULL CHECK (residual_minor >= 0),
    useful_life_months INTEGER NOT NULL CHECK (useful_life_months >= 1),
    acquired_on DATE NOT NULL,
    CHECK (cost_minor >= residual_minor)
);

CREATE TABLE depreciation_runs (
    id UUID PRIMARY KEY,
    period_year INTEGER NOT NULL,
    period_month INTEGER NOT NULL CHECK (period_month BETWEEN 1 AND 12),
    posted_at TIMESTAMPTZ NOT NULL,
    UNIQUE (period_year, period_month)
);

CREATE TABLE depreciation_lines (
    id UUID PRIMARY KEY,
    run_id UUID NOT NULL REFERENCES depreciation_runs (id),
    asset_id UUID NOT NULL REFERENCES assets (id),
    month_index INTEGER NOT NULL,
    amount_minor BIGINT NOT NULL CHECK (amount_minor > 0),
    UNIQUE (asset_id, run_id)
);

CREATE TABLE journal_entries (
    id UUID PRIMARY KEY,
    run_id UUID NOT NULL UNIQUE REFERENCES depreciation_runs (id),
    memo VARCHAR(200) NOT NULL
);

CREATE TABLE journal_lines (
    id UUID PRIMARY KEY,
    entry_id UUID NOT NULL REFERENCES journal_entries (id),
    account_code VARCHAR(16) NOT NULL,
    debit_minor BIGINT NOT NULL DEFAULT 0 CHECK (debit_minor >= 0),
    credit_minor BIGINT NOT NULL DEFAULT 0 CHECK (credit_minor >= 0),
    CHECK (
        (debit_minor > 0 AND credit_minor = 0)
        OR (credit_minor > 0 AND debit_minor = 0)
    )
);

INSERT INTO assets (id, code, name, cost_minor, residual_minor, useful_life_months, acquired_on) VALUES
    ('11111111-1111-1111-1111-111111111111', 'FA-LAPTOP', 'Office laptop', 12000000, 0, 36, '2026-10-01'),
    ('22222222-2222-2222-2222-222222222222', 'FA-PRESS', 'Packing press', 25000001, 1, 48, '2026-11-01');
