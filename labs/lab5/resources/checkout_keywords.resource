*** Settings ***
Documentation     Reusable high-level business keywords and assertions for the Checkout Portal.
Library           Browser
Resource          locators.resource

*** Variables ***
${AUT_PATH}       ${CURDIR}/../aut/checkout_portal.html
${VALID_EMAIL}    student@e.braude.ac.il

*** Keywords ***
Open Checkout Application
    [Documentation]    Launches Chromium browser and navigates to local checkout_portal.html.
    New Browser        browser=chromium    headless=False
    New Context        viewport={'width': 1280, 'height': 850}
    New Page           file://${AUT_PATH}
    Get Title          ==    Braude Course Checkout Portal

Close Checkout Application
    [Documentation]    Tears down the active browser session.
    Close Browser

Reset Portal State
    [Documentation]    Reloads the page to ensure clean initial state between tests.
    Reload

Select Course By Value
    [Documentation]    Selects a course from dropdown by its option value (e.g., '300' or '450').
    [Arguments]        ${course_price_value}
    Select Options By  ${SELECT_COURSE}    value    ${course_price_value}

Set Seat Quantity
    [Documentation]    Types the desired seat count into the quantity input field.
    [Arguments]        ${quantity}
    Fill Text          ${INPUT_QUANTITY}    ${quantity}

Fill Customer Details
    [Documentation]    Fills full student name and email address into the checkout form.
    [Arguments]        ${name}    ${email}
    Fill Text          ${INPUT_CUSTOMER_NAME}     ${name}
    Fill Text          ${INPUT_CUSTOMER_EMAIL}    ${email}

Submit Order
    [Documentation]    Clicks the primary submission button.
    Click              ${BTN_SUBMIT_ORDER}

Verify Order Summary Calculation
    [Documentation]    Asserts exact values across Subtotal, Discount, VAT, and Final Total.
    [Arguments]        ${expected_subtotal}    ${expected_discount}    ${expected_vat}    ${expected_total}
    Get Text           ${LBL_SUBTOTAL}    ==    ${expected_subtotal}
    Get Text           ${LBL_DISCOUNT}    ==    ${expected_discount}
    Get Text           ${LBL_VAT}         ==    ${expected_vat}
    Get Text           ${LBL_TOTAL}       ==    ${expected_total}

Verify Order Confirmation Displayed
    [Documentation]    Verifies that the order confirmation card is visible with CONFIRMED badge.
    [Arguments]        ${expected_customer_name}
    Get Element States    ${SEC_CONFIRMATION}        contains    visible
    Get Text              ${LBL_ORDER_STATUS}        ==          CONFIRMED
    Get Text              ${LBL_CONFIRMED_CUSTOMER}  ==          ${expected_customer_name}
    Get Text              ${LBL_ORDER_ID}            *=          ORD-

Verify Confirmed Course
    [Documentation]    Verifies the course name shown on the confirmation card.
    [Arguments]    ${expected_course}
    Get Text    ${LBL_CONFIRMED_COURSE}    ==    ${expected_course}

Place Order Without Coupon
    [Documentation]    Full purchase flow: course, seats, customer, submit.
    ...                The email is optional and has a default value.
    [Arguments]    ${course_value}    ${quantity}    ${name}    ${email}=${VALID_EMAIL}
    Select Course By Value    ${course_value}
    Set Seat Quantity    ${quantity}
    Fill Customer Details    ${name}    ${email}
    Submit Order