# PR plan (Phase 0 → 14)

Each implementation PR stays small. Non-trivial logic gets a follow-up tests PR.
**Do not delete branches after merge.**

## Completed (through #12)

Phase 0 foundation, Phase 1 identity (auth/profile/address/verification), lender inventory list.

## Next 50+ tiny PRs (dependency order)

### Catalog domain (#13–#30)
1. `feat/item-status-enum`
2. `feat/item-category-enum`
3. `feat/item-condition-enum`
4. `feat/item-domain-model`
5. `feat/item-media-domain`
6. `feat/pricing-billing-period`
7. `feat/pricing-domain-model`
8. `feat/platform-fee-calculator`
9. `test/platform-fee-calculator`
10. `feat/suggested-deposit-calculator`
11. `test/suggested-deposit-calculator`
12. `feat/item-availability-domain`
13. `feat/item-policies-domain`
14. `feat/prohibited-categories-rule`
15. `test/prohibited-categories-rule`
16. `feat/catalog-create-item-mock`
17. `feat/catalog-update-archive-mock`
18. `feat/catalog-repository-write-apis`

### Catalog UI (#31–#40)
19. `feat/item-editor-ui-state`
20. `feat/item-editor-viewmodel`
21. `feat/item-editor-screen`
22. `feat/item-editor-nav-wire`
23. `feat/category-picker-component`
24. `feat/pricing-preview-component`
25. `feat/availability-calendar-ui-shell`
26. `feat/lender-item-detail-owner-view`
27. `feat/archive-pause-item-actions`
28. `feat/media-min-photos-validation-ui`

### Discovery (#41–#52)
29. `feat/home-sections-domain`
30. `feat/search-filters-domain`
31. `feat/mock-search-api`
32. `feat/discovery-home-screen`
33. `feat/search-screen-shell`
34. `feat/item-detail-public-view`
35. `feat/favorites-local-store`
36. `feat/notify-when-available-mock`
37. `feat/map-list-twin-shell`
38. `test/search-filters`
39. `androidTest/discovery-home`
40. `androidTest/item-detail-public`

### Instrumented / quality (#53–#62)
41. `chore/androidtest-compose-rule`
42. `androidTest/profile-selection`
43. `androidTest/role-hub-guest`
44. `androidTest/inventory-list`
45. `androidTest/sign-in-screen`
46. `androidTest/otp-screen`
47. `androidTest/profile-edit`
48. `androidTest/address-privacy-copy`
49. `androidTest/verification-screen`
50. `test/verification-high-risk-gate`

### Booking foundation (#63+)
51. `feat/booking-status-enum`
52. `feat/booking-domain-model`
53. `feat/booking-state-transitions`
54. `test/booking-state-transitions`
55. …continue escrow/checklist/reputation slices similarly
