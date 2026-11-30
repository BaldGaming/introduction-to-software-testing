*** Settings ***
Documentation     Data-driven coupon validation matrix testing valid, whitespace-padded, and invalid coupon codes.
Resource          ../resources/checkout_keywords.resource
Suite Setup       Open Checkout Application
Suite Teardown    Close Checkout Application
Test Setup        Reset Portal State

*** Test Cases ***
Coupon Validation Matrix
    [Documentation]    Evaluates all six coupon scenarios against SRS pricing and coupon validation rules.
    [Tags]             DataDriven    Coupons
    [Template]         Verify Coupon Scenario
    # Coupon Code                 Expected Status    Expected Discount    Expected VAT    Expected Total
    BRAUDE10                      accepted           30 ILS               48.60 ILS       318.60 ILS
    BRAUDE20                      accepted           60 ILS               43.20 ILS       283.20 ILS
    ${SPACE}BRAUDE10${SPACE}      accepted           30 ILS               48.60 ILS       318.60 ILS
    braude10                      rejected           0 ILS                54.00 ILS       354.00 ILS
    !@#$%                         rejected           0 ILS                54.00 ILS       354.00 ILS
    INVALID_CODE                  rejected           0 ILS                54.00 ILS       354.00 ILS

*** Keywords ***
Verify Coupon Scenario
    [Documentation]    Resets the page, applies a coupon on 1 seat of Software Testing (300 ILS), and checks status and totals.
    [Arguments]        ${coupon_code}    ${expected_status}    ${expected_discount}    ${expected_vat}    ${expected_total}
    Reset Portal State
    Select Course By Value    300
    Set Seat Quantity         1
    Apply Discount Coupon And Wait For Resolution    ${coupon_code}
    IF    '${expected_status}' == 'accepted'
        Verify Coupon Applied Successfully
    ELSE
        Verify Coupon Rejection Message
    END
    Verify Order Summary Calculation
    ...    expected_subtotal=300 ILS
    ...    expected_discount=${expected_discount}
    ...    expected_vat=${expected_vat}
    ...    expected_total=${expected_total}