# Neighbor Tool Share

**Neighbor Tool Share** is a Jetpack Compose Android demo of hyperlocal peer-to-peer tool lending. Neighbors list tools, borrowers reserve nearby items, the app holds a digital deposit, both parties complete pickup/return photo checklists, and reputation scores unlock better matching over time.

Application ID: `com.neighbortoolshare`

> **Phase 1 (today):** fully offline demo for live presentation.  
> **Phase 2 (later):** swap mock repositories for a real API without rewriting the UI loop.

---

## What the app does

| Role | Planned experience |
|------|--------------------|
| **Borrower** | Discover nearby tools, reserve a slot, authorize a deposit hold, complete pickup/return checklists, rate the lender. |
| **Lender** | List tools with pricing and availability, accept or refuse requests, inspect returns, release or dispute deposits, request payouts. |
| **Admin / operations** | Review disputes, evidence packages, deposit decisions, and suspensions. |
| **Neighborhood / trust** | Verification status, reputation bands, building/street groups. |

Money is stored in **minor units** (default currency `USD` in seed data) with a separate rental charge and deposit hold.

---

## Screenshots

Placeholder slots — filled as each screen lands (`docs/screenshots/`).

### Shared

| Home (scaffold) | Demo profile switcher |
| --- | --- |
| ![Home scaffold](docs/screenshots/01-home-scaffold.png) | ![Demo switcher](docs/screenshots/02-demo-switcher.png) |

### Borrower

| Discovery | Item detail | Booking | Pickup checklist | Return checklist |
| --- | --- | --- | --- | --- |
| ![Discovery](docs/screenshots/03-discovery.png) | ![Item detail](docs/screenshots/04-item-detail.png) | ![Booking](docs/screenshots/05-booking.png) | ![Pickup](docs/screenshots/06-pickup-checklist.png) | ![Return](docs/screenshots/07-return-checklist.png) |

### Lender

| Inventory | Item editor | Incoming requests | Return review | Wallet |
| --- | --- | --- | --- | --- |
| ![Inventory](docs/screenshots/08-lender-inventory.png) | ![Editor](docs/screenshots/09-item-editor.png) | ![Requests](docs/screenshots/10-incoming-requests.png) | ![Return review](docs/screenshots/11-return-review.png) | ![Wallet](docs/screenshots/12-wallet.png) |

### Admin & trust

| Dispute queue | Profile / reputation |
| --- | --- |
| ![Disputes](docs/screenshots/13-dispute-queue.png) | ![Reputation](docs/screenshots/14-reputation.png) |

---

## How to run

1. Open the project in Android Studio or Cursor.
2. Sync Gradle.
3. Run the `app` configuration on an API 34+ emulator or device.

```bash
./gradlew assembleDebug
```

No network account, maps API key, or payment credentials are required for the offline demo.

---

## How to test

```bash
./gradlew assembleDebug lintDebug testDebugUnitTest
```

---

## Architecture (high level)

```
Compose screen → ViewModel → repository contract → data source → Mock API
```

- **UI:** Jetpack Compose, Material 3, unidirectional state (`Loading | Empty | Content | Error`).
- **DI:** Hilt (mock data sources bound for the demo environment).
- **Navigation:** typed Compose Navigation routes.
- **i18n:** English (default), Portuguese (Brazil), Spanish, French.

---

## Demo profiles

Coming in a later slice: borrower, lender, admin, and neighborhood/trust profiles sharing one mock source of truth, plus a scenario switcher (accept, refuse, no-show, deposit decline, damage, auto-release, overdue, paused item, unverified block).

---

## Roadmap

| Phase | Focus | Status |
|-------|--------|--------|
| 0 | Foundation (scaffold, theme, nav, mock skeleton, seed, demo switcher, i18n structure) | Done |
| 1 | Identity, trust, profiles | In progress (auth, profile, address, verification) |
| 2 | Catalog (lender) | Planned |
| 3 | Discovery (borrower) | Planned |
| 4 | Booking | Planned |
| 5 | Escrow / digital deposit | Planned |
| 6 | Pickup handoff + checklist | Planned |
| 7 | During loan | Planned |
| 8 | Return checklist | Planned |
| 9 | Reputation & reviews | Planned |
| 10 | Chat & notifications | Planned |
| 11 | Wallet & payouts | Planned |
| 12 | Disputes & admin | Planned |
| 13 | Neighborhood / community | Planned |
| 14 | Demo ops, polish, quality | Planned |

---

## License

Private demo project.
