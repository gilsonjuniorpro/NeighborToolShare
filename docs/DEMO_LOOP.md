Prerequisite: `./gradlew assembleDebug` and install the debug APK.

# Live demo loop checklist

Use this sequence on a debug build with restored demo data.

1. Profile selection → Borrower → Sign in (`ava@neighbor.demo` / OTP `123456`).
2. Discovery → open an item → favorite → Notify when available → Request booking.
3. Switch to Lender (`marcus@neighbor.demo`) → Incoming bookings → Confirm.
4. Borrower → My bookings → Booking detail → Ready for pickup → Pickup checklist → Start active.
5. Active loan → optional Extend by 1 day → Mark return pending → Return checklist.
6. Lender → Release deposit (or Retain half) / Borrower → Open dispute when needed.
7. Admin → Dispute queue → Mark decided; Demo scenarios → latency/failure knobs.
8. Neighborhood → Neighborhood groups; Profile → reputation band.
9. Lender wallet → Request payout; Notifications inbox → Mark read; Booking chat.

Tip: Restore demo data first so the expanded catalog seed is loaded.
