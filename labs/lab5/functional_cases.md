Case: "Checkout Order Flow (Happy Path)".
--- Scenario 1 --- (baseline purchase of 1 seat without coupon)
EXISTS - Fresh checkout portal (Software Testing = 300 ILS, 1 seat, no coupon)
INPUT - Course: Software Testing (300 ILS), Seats: 1, Name: "Israel Israeli", Email: "israel@e.braude.ac.il", Click: Confirm and Pay
EXPECTED OUTPUT - Subtotal: 300 ILS, Discount: 0 ILS, VAT: 54.00 ILS, Total: 354.00 ILS | Order CONFIRMED (Customer: Israel Israeli, ID: ORD-...)

--- Scenario 2 --- (calculating summary for multiple seats without coupon)
EXISTS - Fresh checkout portal (no coupon)
INPUT - Course: Software Testing (300 ILS), Seats: 2
EXPECTED OUTPUT - Subtotal: 600 ILS, Discount: 0 ILS, VAT: 108.00 ILS, Total: 708.00 ILS

--- Scenario 3 --- (placing a full order and verifying the selected course on confirmation card)
EXISTS - Fresh checkout portal (no coupon)
INPUT - Course: Advanced Automation (450 ILS), Seats: 1, Name: "Dana Cohen", Email: "student@e.braude.ac.il", Click: Confirm and Pay
EXPECTED OUTPUT - Order CONFIRMED (Customer: Dana Cohen, Course: "Advanced Automation (450 ILS)", ID: ORD-...)


Case: "Seat Quantity & Form Validation".
--- Scenario 1 --- (entering zero seats)
EXISTS - Fresh checkout portal (Course: Software Testing 300 ILS)
INPUT - Seats: 0, Name: "Dana Cohen", Email: "student@e.braude.ac.il", Click: Confirm and Pay
EXPECTED OUTPUT - Subtotal: 0 ILS, Discount: 0 ILS, VAT: 0.00 ILS, Total: 0.00 ILS | ERROR ("Please fill all fields with valid information.", confirmation hidden)

--- Scenario 2 --- (entering a negative seat quantity)
EXISTS - Fresh checkout portal (Course: Software Testing 300 ILS)
INPUT - Seats: -3, Name: "Dana Cohen", Email: "student@e.braude.ac.il", Click: Confirm and Pay
EXPECTED OUTPUT - Subtotal: 0 ILS, Discount: 0 ILS, VAT: 0.00 ILS, Total: 0.00 ILS | ERROR ("Please fill all fields with valid information.", confirmation hidden)

--- Scenario 3 --- (ordering the maximum valid boundary of 10 seats)
EXISTS - Fresh checkout portal (Course: Software Testing 300 ILS)
INPUT - Seats: 10, Name: "Dana Cohen", Email: "student@e.braude.ac.il", Click: Confirm and Pay
EXPECTED OUTPUT - Subtotal: 3000 ILS, Discount: 0 ILS, VAT: 540.00 ILS, Total: 3540.00 ILS | Order CONFIRMED (Customer: Dana Cohen, ID: ORD-...)

--- Scenario 4 --- (ordering above the upper boundary limit of 10 seats)
EXISTS - Fresh checkout portal (Course: Software Testing 300 ILS)
INPUT - Seats: 11, Name: "Dana Cohen", Email: "student@e.braude.ac.il", Click: Confirm and Pay
EXPECTED OUTPUT - ERROR ("Maximum 10 seats per booking.", confirmation hidden) [FAILS IN AUT -> DEF-02: order confirmed instead of blocked]

--- Scenario 5 --- (submitting the form without entering name or email)
EXISTS - Fresh checkout portal (Default: Software Testing 300 ILS, 1 seat, empty Name & Email)
INPUT - Click: Confirm and Pay
EXPECTED OUTPUT - ERROR ("Please fill all fields with valid information.", confirmation hidden)


Case: "Discount Coupon Matrix".
--- Scenario 1 --- (applying valid 10% coupon code)
EXISTS - Course: Software Testing (300 ILS), Seats: 1
INPUT - Coupon: "BRAUDE10", Click: Apply (wait for spinner resolution)
EXPECTED OUTPUT - "Coupon applied successfully!" | Subtotal: 300 ILS, Discount: 30 ILS, VAT: 48.60 ILS, Total: 318.60 ILS [FAILS IN AUT -> DEF-01: VAT is 54.00 ILS, Total is 324.00 ILS]

--- Scenario 2 --- (applying valid 20% coupon code)
EXISTS - Course: Software Testing (300 ILS), Seats: 1
INPUT - Coupon: "BRAUDE20", Click: Apply (wait for spinner resolution)
EXPECTED OUTPUT - "Coupon applied successfully!" | Subtotal: 300 ILS, Discount: 60 ILS, VAT: 43.20 ILS, Total: 283.20 ILS [FAILS IN AUT -> DEF-01: VAT is 54.00 ILS, Total is 294.00 ILS]

--- Scenario 3 --- (applying valid coupon padded with leading and trailing spaces)
EXISTS - Course: Software Testing (300 ILS), Seats: 1
INPUT - Coupon: " BRAUDE10 ", Click: Apply (wait for spinner resolution)
EXPECTED OUTPUT - "Coupon applied successfully!" | Subtotal: 300 ILS, Discount: 30 ILS, VAT: 48.60 ILS, Total: 318.60 ILS [FAILS IN AUT -> DEF-01: VAT is 54.00 ILS, Total is 324.00 ILS]

--- Scenario 4 --- (applying lowercase coupon code - case-sensitivity check)
EXISTS - Course: Software Testing (300 ILS), Seats: 1
INPUT - Coupon: "braude10", Click: Apply (wait for spinner resolution)
EXPECTED OUTPUT - ERROR ("Invalid coupon code") | Subtotal: 300 ILS, Discount: 0 ILS, VAT: 54.00 ILS, Total: 354.00 ILS

--- Scenario 5 --- (applying special characters as coupon code)
EXISTS - Course: Software Testing (300 ILS), Seats: 1
INPUT - Coupon: "!@#$%", Click: Apply (wait for spinner resolution)
EXPECTED OUTPUT - ERROR ("Invalid coupon code") | Subtotal: 300 ILS, Discount: 0 ILS, VAT: 54.00 ILS, Total: 354.00 ILS

--- Scenario 6 --- (applying an unrecognized coupon code)
EXISTS - Course: Software Testing (300 ILS), Seats: 1
INPUT - Coupon: "INVALID_CODE", Click: Apply (wait for spinner resolution)
EXPECTED OUTPUT - ERROR ("Invalid coupon code") | Subtotal: 300 ILS, Discount: 0 ILS, VAT: 54.00 ILS, Total: 354.00 ILS