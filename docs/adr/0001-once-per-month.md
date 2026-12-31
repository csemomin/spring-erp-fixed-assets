# One depreciation run per month

## Context

A second run for the same month would post the same expense twice.

## Decision

`depreciation_runs` is unique on year and month. A second post returns 409.

## Alternatives

Allow a reverse then a new run. That is more accounting work than this project needs.

## Consequences

A wrong run has to be corrected outside this API. The README says that.
