# Architecture overview

Offline demo stack:

```
Compose UI → ViewModel → repository interface → Mock*Api → DemoNetworkSimulator → in-memory seed
```

Key domains: auth, catalog, search, booking, checklist, escrow, disputes, reputation, wallet, chat, notifications, neighborhood, demo ops.

Navigation uses typed kotlinx.serialization routes in `NeighborToolShareNavHost`.
