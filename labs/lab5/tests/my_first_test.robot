*** Settings ***
Documentation     My first own tests for the Checkout Portal.
Resource          ../resources/checkout_keywords.resource
Suite Setup       Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup        Reset Portal State


*** Test Cases ***
Two Seats Without Coupon
    [Documentation]    2 seats of Software Testing, no coupon.
    [Tags]    MyTests
    Select Course By Value    300
    Set Seat Quantity    2
    Verify Order Summary Calculation
    ...    expected_subtotal=600 ILS
    ...    expected_discount=0 ILS
    ...    expected_vat=108.00 ILS
    ...    expected_total=708.00 ILS

Order Confirmation Shows Selected Course
    [Documentation]    Ordering Advanced Automation shows that course on the confirmation card.
    [Tags]    MyTests    Confirmation
    Place Order Without Coupon    450    1    Dana Cohen
    Verify Order Confirmation Displayed    expected_customer_name=Dana Cohen
    Verify Confirmed Course    Advanced Automation (450 ILS)