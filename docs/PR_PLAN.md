# PR plan (Phase 0 → 14)

Each implementation PR stays small. Non-trivial logic gets a follow-up tests PR.

## Phase 0 — Foundation

| # | Branch | Objective | Acceptance |
|---|--------|-----------|------------|
| 0.1 | `feat/scaffold-theme-nav` | Compose app scaffold, Material 3 theme, empty NavHost, README stub, i18n folders | App launches to home placeholder; assemble/lint/unit test green |
| 0.2 | `feat/core-result-money` | Core `Result`/`AppError`, `Money`, datetime helpers, logging facade | Pure types compile; formatters handle USD minor units |
| 0.3 | `feat/shared-ui-components` | Loading, Error, Empty, PrimaryButton, MoneyText | Components render preview-ready states |
| 0.4 | `feat/mock-backend-skeleton` | Mock data-source DI bindings + empty Mock APIs | Hilt binds mock sources; swap point documented |
| 0.5 | `feat/seed-restore-demo` | Seed engine + restore demo data | Restore resets in-memory store to seed |
| 0.6 | `feat/demo-profile-switcher-shell` | Demo profile switcher shell UI | Can pick borrower/lender/admin/neighborhood stubs |
| 0.7 | `chore/baseline-ci` | Baseline instrumentation for build/lint/test | CI or local script documented |

## Later phases

Follow the master roadmap: identity → catalog → discovery → booking → escrow → checklists → reputation → chat → wallet → disputes → neighborhood → polish.
