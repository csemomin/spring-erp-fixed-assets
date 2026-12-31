# Remainder in the early months

## Context

Straight-line division often leaves leftover minor units. Dropping them makes the asset never reach residual value.

## Decision

The leftover units are added one each to the first months of useful life. Every amount stays an integer.

## Alternatives

Put the remainder on the last month only. That is simpler to explain and leaves early months slightly low.

## Consequences

The first months can be one minor unit higher than later months. The total still equals cost minus residual.
