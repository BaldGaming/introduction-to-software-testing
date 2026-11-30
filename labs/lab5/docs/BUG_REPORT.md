# Defect Investigation Report
**Course:** Introduction to Software Testing  
**Students:** [Itay Rosen] | [Nicole Kaplinski]  
**Date:** 2026-11-30

---

## Defect Summary
| Defect ID | Associated Test Suite | Affected Feature | Severity |
| :--- | :--- | :--- | :--- |
| **DEF-01** | `smoke_tests.robot`, `data_driven_tests.robot` | VAT & Total calculation with coupon | High |
| **DEF-02** | `validation_tests.robot` | Seat quantity upper boundary limit | Medium |

---

### Defect 1: Incorrect VAT Base on Discounted Orders
* **Test Case Name:** `Coupon Validation Matrix` (and the discounted coupon test in `smoke_tests.robot`)
* **Steps to Reproduce:**
  1. Select course: Software Testing (300 ILS)
  2. Set quantity: 1
  3. Apply coupon code: `BRAUDE10` (10% discount)
  4. Inspect summary section.
* **Mathematical Discrepancy (SRS vs. Actual):**
  * Expected Discounted Subtotal: `270 ILS` (`300 - 30`)
  * Expected VAT (18% of Discounted Subtotal): `48.60 ILS` (`270 * 0.18`) — Expected Total: `318.60 ILS`
  * Actual VAT displayed in AUT: `54.00 ILS` (`300 * 0.18`)
  * Actual Total displayed in AUT: `324.00 ILS` (`270 + 54.00`)
* **Root Cause Analysis (from `log.html` & code inspection):**
  * Inside `recalculate()` in `aut/checkout_portal.html`, VAT is calculated from the gross `subtotal` (`const vat = subtotal * 0.18;`) instead of `discountedSubtotal` (`discountedSubtotal * 0.18`). This violates SRS Section 5.1, which requires VAT (18%) to always be computed on the discounted taxable subtotal, causing customers using valid coupons to be overcharged.

---

### Defect 2: Missing Upper Boundary Enforcement on Seats
* **Test Case Name:** `Seat Quantity Exceeding Upper Boundary Is Blocked`
* **Steps to Reproduce:**
  1. Enter seat quantity of: `11`
  2. Fill valid customer details (e.g., `Dana Cohen`, `student@e.braude.ac.il`).
  3. Click "Confirm and Pay".
* **Expected Result (per SRS):**
  * Expected Error Locator / Message: `#quantityBoundaryError` visible displaying `"Maximum 10 seats per booking."`
  * Expected Section Visibility: `#orderFormSection` remains visible; `#confirmationSection` remains hidden (submission blocked).
* **Actual Result:**
  * Yes — the order passed straight to the confirmation screen (`#confirmationSection` became visible with `CONFIRMED` and an `ORD-...` ID), and `#quantityBoundaryError` remained hidden.
* **Impact & Root Cause:**
  * In `aut/checkout_portal.html`, the `#btnSubmitOrder` click handler validates `if (!name || isNaN(qty) || qty <= 0 || !isEmailValid)` and never checks `qty > 10`. Although the `#quantityBoundaryError` element exists in the DOM, no code ever displays it or blocks quantities above 10, violating SRS Section 5.2 and allowing bookings beyond the 10-seat transaction limit.