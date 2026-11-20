# PR plan (Phase 0 → 14)

Each implementation PR stays small. Non-trivial logic gets a follow-up tests PR.
**Do not delete branches after merge.**

## Completed through #105 (high level)

- Phase 0–1 foundation, identity, lender inventory/editor
- Catalog domain, fees, deposits, booking/escrow/dispute foundations
- Discovery: SearchRepository, home rails, search, item detail, map/list shell, favorites, notify-when-available
- Booking UX: request flow, borrower/lender booking lists, confirm + deposit authorize
- Instrumented coverage for discovery, search, item detail, booking screens

## Next slices

1. `feat/open-dispute-ui`
2. `feat/deposit-release-ui`
3. `feat/pickup-checklist-domain`
4. `feat/return-checklist-ui`
5. `feat/reputation-scores-mock`
6. `feat/admin-dispute-queue`
7. `androidTest/map-list-twin`
8. `test/mock-dispute-api`
9. README screenshots + Phase 1 roadmap refresh
