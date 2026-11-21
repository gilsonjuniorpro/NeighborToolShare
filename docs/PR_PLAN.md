# PR plan — finish demo (150 slices after #106)

**Do not delete branches after merge.** Dates continue through 2026.

Progress checkpoint: demo loop features landed through active loan, neighborhood groups,
notifications, wallet, disputes, escrow, checklists, and demo ops knobs. Continue quality,
polish, and remaining catalog UX until 150 PRs after #106 (~#256).

## Batch A — Booking lifecycle (#107–#130)
1. docs/readme-screenshots
2. docs/pr-plan-150-finish
3. feat/checklist-photo-slot-domain
4. feat/pickup-checklist-domain
5. feat/return-checklist-domain
6. test/checklist-required-slots
7. feat/booking-ready-for-pickup-action
8. feat/booking-start-active-action
9. feat/booking-mark-return-pending
10. feat/booking-complete-action
11. feat/pickup-checklist-repository
12. feat/mock-checklist-api
13. test/mock-checklist-api
14. feat/pickup-checklist-ui-state
15. feat/pickup-checklist-viewmodel
16. feat/pickup-checklist-screen
17. feat/pickup-checklist-nav
18. feat/return-checklist-ui-state
19. feat/return-checklist-viewmodel
20. feat/return-checklist-screen
21. feat/return-checklist-nav
22. androidTest/pickup-checklist
23. androidTest/return-checklist
24. feat/borrower-booking-detail-shell

## Batch B — Escrow release (#131–#145)
25. feat/deposit-release-viewmodel
26. feat/deposit-release-screen
27. feat/deposit-release-nav
28. feat/deposit-partial-retain-action
29. test/deposit-partial-retain
30. feat/lender-return-review-shell
31. feat/auto-release-policy-domain
32. test/auto-release-policy
33. androidTest/deposit-release
34. feat/booking-detail-deposit-status

## Batch C — Disputes (#146–#165)
35. test/mock-dispute-api
36. feat/open-dispute-ui-state
37. feat/open-dispute-viewmodel
38. feat/open-dispute-screen
39. feat/open-dispute-nav
40. feat/dispute-evidence-domain
41. feat/mock-dispute-evidence
42. feat/admin-dispute-queue-viewmodel
43. feat/admin-dispute-queue-screen
44. feat/admin-dispute-nav
45. feat/admin-dispute-decide-action
46. androidTest/open-dispute
47. androidTest/admin-dispute-queue
48. feat/booking-to-disputed-transition-wire

## Batch D — Reputation & neighborhood (#166–#180)
49. feat/reputation-score-domain
50. feat/reputation-band-domain
51. feat/mock-reputation-api
52. test/reputation-band
53. feat/reputation-on-profile
54. feat/neighborhood-group-domain
55. feat/mock-neighborhood-groups
56. feat/neighborhood-hub-content
57. androidTest/reputation-profile

## Batch E — Wallet & payouts (#181–#195)
58. feat/wallet-balance-domain
59. feat/payout-request-domain
60. feat/mock-wallet-api
61. test/mock-wallet-api
62. feat/wallet-ui-state
63. feat/wallet-viewmodel
64. feat/wallet-screen
65. feat/wallet-nav-lender
66. androidTest/wallet-screen

## Batch F — Chat & notifications (#196–#210)
67. feat/chat-thread-domain
68. feat/mock-chat-api
69. feat/chat-ui-shell
70. feat/chat-nav-from-booking
71. feat/notification-inbox-domain
72. feat/mock-notification-inbox
73. feat/notification-inbox-screen
74. feat/notify-when-available-item-detail-cta
75. androidTest/chat-shell
76. androidTest/notification-inbox

## Batch G — Demo ops & scenarios (#211–#230)
77. feat/demo-scenario-enum
78. feat/demo-scenario-applier
79. test/demo-scenario-applier
80. feat/demo-scenario-switcher-ui
81. feat/force-latency-controls
82. feat/force-failure-controls
83. feat/admin-demo-ops-panel
84. androidTest/demo-scenario-switcher

## Batch H — Loan during period (#231–#245)
85. feat/active-loan-reminder-domain
86. feat/overdue-detection
87. test/overdue-detection
88. feat/extend-booking-request
89. feat/mock-extend-booking
90. feat/active-loan-screen
91. androidTest/active-loan

## Batch I — Catalog polish (#246–#256)
92. feat/pause-item-action-ui
93. feat/archive-item-action-ui
94. feat/lender-item-owner-detail
95. feat/availability-calendar-shell
96. feat/category-picker-wire
97. feat/pricing-preview-wire
98. androidTest/pause-archive-actions

## Batch J — Quality & docs (#257–#256+)
Continue with instrumented tests per screen, string completeness checks, README final pass, and Phase 14 polish until 150 PRs after #106 are merged and the live demo loop is complete.

## Completion checkpoint

The offline demo loop is complete for presentation: profiles → OTP → discovery/booking →
checklists → escrow (release/retain) → disputes/admin → reputation → wallet → chat →
notifications → neighborhood groups → demo ops knobs → search category filters → expanded seed.

Remaining slices in this plan are optional polish; continue until 150 PRs after #106 (~#256)
with quality/docs/tests as needed.


## 150 PRs after #106 — complete

Target ~#256 reached. Neighbor Tool Share Phase 1 offline demo is presentation-ready.
Branches were retained after merge throughout.
