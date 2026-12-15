*** Settings ***
Documentation     Edge-case and boundary validation tests for seat quantity rules against SRS.pdf.
Resource          ../resources/checkout_keywords.resource
Suite Setup       Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup        Reset Portal State

*** Test Cases ***
Zero Seat Quantity Zeros Summary And Blocks Submission
    [Documentation]    Entering 0 seats must zero out all summary fields and prevent order submission.
    [Tags]             Validation    Quantity    Boundary
    Select Course By Value    300
    Set Seat Quantity         0
    Verify Order Summary Calculation
    ...    expected_subtotal=0 ILS
    ...    expected_discount=0 ILS
    ...    expected_vat=0.00 ILS
    ...    expected_total=0.00 ILS
    Fill Customer Details     Dana Cohen    ${VALID_EMAIL}
    Submit Order
    Verify Form Validation Error Displayed

Negative Seat Quantity Zeros Summary And Blocks Submission
    [Documentation]    Entering a negative seat count must zero out all summary fields and prevent order submission.
    [Tags]             Validation    Quantity    Boundary
    Select Course By Value    300
    Set Seat Quantity         -3
    Verify Order Summary Calculation
    ...    expected_subtotal=0 ILS
    ...    expected_discount=0 ILS
    ...    expected_vat=0.00 ILS
    ...    expected_total=0.00 ILS
    Fill Customer Details     Dana Cohen    ${VALID_EMAIL}
    Submit Order
    Verify Form Validation Error Displayed

Maximum Valid Seat Quantity Of Ten Succeeds
    [Documentation]    Ordering the upper valid boundary of 10 seats calculates totals accurately and completes checkout.
    [Tags]             Validation    Quantity    Boundary
    Select Course By Value    300
    Set Seat Quantity         10
    Verify Order Summary Calculation
    ...    expected_subtotal=3000 ILS
    ...    expected_discount=0 ILS
    ...    expected_vat=540.00 ILS
    ...    expected_total=3540.00 ILS
    Fill Customer Details     Dana Cohen    ${VALID_EMAIL}
    Submit Order
    Verify Order Confirmation Displayed    expected_customer_name=Dana Cohen

Seat Quantity Exceeding Upper Boundary Is Blocked
    [Documentation]    Ordering 11 seats (>10) must display the quantity boundary error and block order confirmation.
    [Tags]             Validation    Quantity    Boundary    Bug
    Select Course By Value    300
    Set Seat Quantity         11
    Fill Customer Details     Dana Cohen    ${VALID_EMAIL}
    Submit Order
    Verify Quantity Boundary Error Displayed

Empty Form Submission Is Blocked
    [Documentation]    Clicking Confirm and Pay without entering any details must show the form error and block checkout.
    [Tags]             Validation    EmptyForm
    Submit Order
    Verify Form Validation Error Displayed