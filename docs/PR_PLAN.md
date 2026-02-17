# PR plan (Phase 0 → 14)

Each implementation PR stays small. Non-trivial logic gets a follow-up tests PR.

## Phase 0 — Foundation

| # | Branch | Objective | Acceptance |
|---|--------|-----------|------------|
| 0.1 | `feat/scaffold-theme-nav` | Compose app scaffold, Material 3 theme, empty NavHost, README stub, i18n folders | **PR #1 draft** |
| 0.2 | `feat/core-result-money` | Core `Result`/`AppError`, `Money`, datetime helpers, logging facade | **PR #2 draft** |
| 0.2t | `test/core-result-money` | Unit tests for Money / AppResult | **PR #3 draft** |
| 0.3 | `feat/shared-ui-components` | Loading, Error, Empty, PrimaryButton, MoneyText | **PR #4 draft** |
| 0.4 | `feat/mock-backend-skeleton` | Mock data-source DI bindings + empty Mock APIs | **PR #5 draft** |
| 0.5 | `feat/seed-restore-demo` | Seed engine + restore demo data | **PR #6 draft** |
| 0.6 | `feat/demo-profile-switcher-shell` | Demo profile switcher shell UI | **PR #7 draft** |
| 0.7 | `chore/baseline-ci` | Baseline instrumentation for build/lint/test | Planned |

## Later phases

Follow the master roadmap: identity → catalog → discovery → booking → escrow → checklists → reputation → chat → wallet → disputes → neighborhood → polish.
