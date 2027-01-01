# spring-erp-fixed-assets

Keep a fixed-asset register, post monthly straight-line depreciation once, and write a balanced journal.

[![CI](https://github.com/csemomin/spring-erp-fixed-assets/actions/workflows/ci.yml/badge.svg)](https://github.com/csemomin/spring-erp-fixed-assets/actions/workflows/ci.yml)

This is a public personal project. The assets and amounts are invented. The rules are examples, not tax depreciation.

## The problem

A fixed-asset register looks finished until the books have to match it.

- A second run for the same month doubles depreciation expense.
- Division remainder is dropped, and the asset never reaches residual value.
- The journal posts, but debit and credit do not match.

This project keeps money in integer minor units and posts each month once.

## What is built

| Area | Status |
| --- | --- |
| Asset register | Built |
| Monthly straight-line depreciation | Built |
| One run per month | Built |
| Balanced journal | Built |
| Tax books, disposal, a screen | Not built |

## Sample run

December 2026 depreciates two seeded assets. Amounts are poisha.

- Office laptop, cost 120,000.00, 36 months, acquired October 2026
- Packing press, cost 250,000.01, residual 0.01, 48 months, acquired November 2026

`POST /api/v1/depreciation-runs` with `{"year":2026,"month":12}` posts the month. The same request again returns 409.

## Run it

You need Docker.

```sh
docker compose up
```

Then:

```sh
curl -s http://localhost:8081/api/v1/assets

curl -s http://localhost:8081/api/v1/depreciation-runs \
  -H 'Content-Type: application/json' \
  -d '{"year":2026,"month":12}'
```

To start over, run `docker compose down --volumes`.

| Variable | Meaning | Default |
| --- | --- | --- |
| `DATABASE_URL` | JDBC URL | `jdbc:postgresql://localhost:5439/assets` |
| `PORT` | HTTP port | `8081` |

The passwords in `docker-compose.yml` are for local use only.

## Architecture

```mermaid
flowchart LR
  client[Client] --> api[Spring Boot API]
  api --> calc[Straight-line calculator]
  api --> db[(PostgreSQL)]
  api --> journal[Journal]
```

## Key decisions

1. [One depreciation run per month](docs/adr/0001-once-per-month.md)
2. [Remainder in the early months](docs/adr/0002-remainder-in-early-months.md)

## Tests

```sh
./mvnw test
```

If the machine has a JRE but no JDK, run the same tests in Docker:

```sh
docker run --rm -v "$PWD":/app -v /var/run/docker.sock:/var/run/docker.sock -w /app maven:3.9.11-eclipse-temurin-25 mvn test
```

| Claim | Test |
| --- | --- |
| Remainder stays in minor units | `remainderIsSpreadOverTheFirstMonths` |
| Months add up to the depreciable amount | `monthsStayInMinorUnitsAndAddUpToTheDepreciableAmount` |
| A month posts once and the journal balances | `aMonthPostsOnceAndTheJournalBalances` |
| Of 8 parallel runs for one month, 1 posts and 7 get 409 | `parallelRunsForOneMonthPostOnceAndTheRestConflict` |

## Limitations

There is no disposal, tax depreciation, or hosted demo.

## License

[MIT](LICENSE)
