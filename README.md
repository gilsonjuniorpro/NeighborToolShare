# Neighbor Tool Share

**Neighbor Tool Share** is a Jetpack Compose Android demo of hyperlocal peer-to-peer tool lending. Neighbors list tools, borrowers reserve nearby items, the app holds a digital deposit, both parties complete pickup/return photo checklists, and reputation scores unlock better matching over time.

Application ID: `com.neighbortoolshare`

> **Phase 1 (today):** fully offline demo for live presentation — **demo-ready**.  
> **Phase 2 (later):** swap mock repositories for a real API without rewriting the UI loop.

---

## What the app does

| Role | What you can do today |
|------|------------------------|
| **Borrower** | Sign in with demo OTP, discover/search tools, favorite items, request bookings, run pickup/return checklists, chat, open disputes, extend active loans, and read notifications. |
| **Lender** | Manage inventory (pause/archive/publish), confirm bookings (deposit authorize), release deposits, and request wallet payouts. |
| **Admin / operations** | Review the dispute queue, decide cases, and use Demo ops (scenarios, latency, forced failures). |
| **Neighborhood / trust** | Browse neighborhood groups and reputation bands on profile. |

Money is stored in **minor units** (default currency `USD` in seed data) with a separate rental charge and deposit hold.

---

## Screenshots

Captured on a Pixel 9 Pro XL emulator (`docs/screenshots/`, 1344×2992).  
All shots render at the same width in 3-column tables.  
Regenerate with `python3 docs/capture_screenshots.py` (debug build installed on a running emulator/device).

### Shared

| Profile selection | Sign in | OTP |
| :---: | :---: | :---: |
| <img src="docs/screenshots/01-profile-selection.png" width="180" alt="Profile selection" /> | <img src="docs/screenshots/03-sign-in.png" width="180" alt="Sign in" /> | <img src="docs/screenshots/04-otp.png" width="180" alt="OTP" /> |

### Borrower

| Borrower hub | Profile | Address |
| :---: | :---: | :---: |
| <img src="docs/screenshots/05-borrower-hub-signed-in.png" width="180" alt="Borrower hub" /> | <img src="docs/screenshots/06-profile.png" width="180" alt="Profile" /> | <img src="docs/screenshots/07-address.png" width="180" alt="Address" /> |

| Verification | Discovery | Search results |
| :---: | :---: | :---: |
| <img src="docs/screenshots/08-verification.png" width="180" alt="Verification" /> | <img src="docs/screenshots/09-discovery.png" width="180" alt="Discovery" /> | <img src="docs/screenshots/10-search-results.png" width="180" alt="Search results" /> |

| Item detail | Booking request | Map / list |
| :---: | :---: | :---: |
| <img src="docs/screenshots/11-item-detail.png" width="180" alt="Item detail" /> | <img src="docs/screenshots/12-booking-request.png" width="180" alt="Booking request" /> | <img src="docs/screenshots/13-map-list.png" width="180" alt="Map list" /> |

| My bookings | | |
| :---: | :---: | :---: |
| <img src="docs/screenshots/14-borrower-bookings.png" width="180" alt="Borrower bookings" /> | | |

### Lender

| Lender hub | Inventory | Item editor |
| :---: | :---: | :---: |
| <img src="docs/screenshots/15-lender-hub-signed-in.png" width="180" alt="Lender hub" /> | <img src="docs/screenshots/16-lender-inventory.png" width="180" alt="Inventory" /> | <img src="docs/screenshots/17-item-editor.png" width="180" alt="Item editor" /> |

| Incoming bookings | | |
| :---: | :---: | :---: |
| <img src="docs/screenshots/18-incoming-bookings.png" width="180" alt="Incoming bookings" /> | | |

### Admin & neighborhood

| Admin hub | Neighborhood hub | |
| :---: | :---: | :---: |
| <img src="docs/screenshots/19-admin-hub.png" width="180" alt="Admin hub" /> | <img src="docs/screenshots/20-neighborhood-hub.png" width="180" alt="Neighborhood hub" /> | |

---

## How to run

## How to present

1. `./gradlew assembleDebug` and install on an API 34+ emulator.
2. Follow [`docs/DEMO_LOOP.md`](docs/DEMO_LOOP.md).
3. Use Demo scenarios under the admin hub to coach latency/failure paths.


1. Open the project in Android Studio or Cursor.
2. Sync Gradle.
3. Run the `app` configuration on an API 34+ emulator or device.

```bash
./gradlew assembleDebug
```

No network account, maps API key, or payment credentials are required for the offline demo.

Presentation path: see [`docs/DEMO_LOOP.md`](docs/DEMO_LOOP.md).

Demo sign-in (OTP always `123456`):

- `ava@neighbor.demo` — borrower
- `marcus@neighbor.demo` — lender
- `admin@neighbor.demo` — admin

---

## How to test

```bash
./gradlew assembleDebug lintDebug testDebugUnitTest
```

Instrumented Compose tests live under `app/src/androidTest/` and cover hubs, discovery, booking,
checklists, escrow, disputes, wallet, chat, notifications, neighborhood groups, and demo ops shells.

Unit tests under `app/src/test/` cover money, booking/escrow transitions, overdue detection,
reputation bands, checklists, wallet/chat/notification mocks, and demo scenario helpers.

Locale parity: `python3 docs/check_string_parity.py`

See also [`docs/QUALITY.md`](docs/QUALITY.md).

---

## Architecture (high level)

See also [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md).


```
Compose screen → ViewModel → repository contract → data source → Mock API
```

- **UI:** Jetpack Compose, Material 3, unidirectional state (`Loading | Empty | Content | Error`).
- **DI:** Hilt (mock data sources bound for the demo environment).
- **Navigation:** typed Compose Navigation routes.
- **Persistence:** DataStore for demo session, auth session, and favorites.
- **i18n:** English (default), Portuguese (Brazil), Spanish, French.

---

## Demo profiles

Use **Choose a demo profile** to switch roles. **Restore demo data** reloads the offline seed catalog. The last selected profile is saved on device.

---

## Roadmap

| Phase | Focus | Status |
|-------|--------|--------|
| 0 | Foundation (scaffold, theme, nav, mock skeleton, seed, demo switcher, i18n) | Done |
| 1 | Identity, trust, profiles | Done (auth OTP, profile, address, verification) |
| 2 | Catalog (lender) | Done (inventory, editor, mock CRUD) |
| 3 | Discovery (borrower) | Done (home rails, search, item detail, map/list shell, favorites) |
| 4 | Booking | Done (request, lists, detail lifecycle, chat) |
| 5 | Escrow / digital deposit | Done (authorize, release UI, auto-release policy) |
| 6 | Pickup handoff + checklist | Done |
| 7 | During loan | Done (overdue, active loan extend, chat) |
| 8 | Return checklist | Done |
| 9 | Reputation & reviews | Done (scores/bands on profile) |
| 10 | Chat & notifications | Done (booking chat, notify CTA, inbox) |
| 11 | Wallet & payouts | Done (lender wallet + payout request) |
| 12 | Disputes & admin | Done (open dispute + admin queue + demo ops) |
| 13 | Neighborhood / community | Done (groups list) |
| 14 | Demo ops, polish, quality | Done (scenarios, latency, failure knobs) |

---

## License

Private demo project.
