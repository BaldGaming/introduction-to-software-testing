# Defect Investigation Report
**Course:** Introduction to Software Testing  
**Students:** [Student 1 Name & ID] | [Student 2 Name & ID]  
**Date:** [Submission Date]

---

## Defect Summary
| Defect ID | Associated Test Suite | Affected Feature | Severity |
| :--- | :--- | :--- | :--- |
| **DEF-01** | `smoke_tests.robot` | VAT & Total calculation with coupon | High |
| **DEF-02** | `validation_tests.robot` | Seat quantity upper boundary limit | Medium |

---

### Defect 1: [Short Title - e.g., Incorrect VAT Base on Discounted Orders]
* **Test Case Name:** 
* **Steps to Reproduce:**
  1. Select course: 
  2. Set quantity: 
  3. Apply coupon code: 
  4. Inspect summary section.
* **Mathematical Discrepancy (SRS vs. Actual):**
  * Expected Discounted Subtotal: 
  * Expected VAT (18% of Discounted Subtotal): 
  * Actual VAT displayed in AUT: 
  * Actual Total displayed in AUT: 
* **Root Cause Analysis (from `log.html` & code inspection):**
  * What is the application doing wrong?

---

### Defect 2: [Short Title - e.g., Missing Upper Boundary Enforcement on Seats]
* **Test Case Name:** 
* **Steps to Reproduce:**
  1. Enter seat quantity of: 
  2. Fill valid customer details.
  3. Click "Confirm and Pay".
* **Expected Result (per SRS):**
  * Expected Error Locator / Message: 
  * Expected Section Visibility: 
* **Actual Result:**
  * Did the order pass to confirmation?
* **Impact & Root Cause:**