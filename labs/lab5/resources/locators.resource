*** Settings ***
Documentation     Locators and selectors mapping for the Checkout Portal application.
...               Contains all element selectors decoupled from test logic and keywords.

*** Variables ***
# --- Form Inputs ---
${SELECT_COURSE}                id=courseSelect
${INPUT_QUANTITY}               id=quantityInput
${INPUT_CUSTOMER_NAME}          id=customerName
${INPUT_CUSTOMER_EMAIL}         id=customerEmail
${BTN_SUBMIT_ORDER}             id=btnSubmitOrder

# --- Coupon Controls ---
${INPUT_COUPON}                 id=couponInput
${BTN_APPLY_COUPON}             id=btnApplyCoupon
${SPINNER_COUPON}               id=couponSpinner

# --- Feedback & Status Messages ---
${MSG_FORM_VALIDATION_ERROR}    id=formValidationError
${MSG_COUPON_SUCCESS}           id=couponStatusSuccess
${MSG_COUPON_ERROR}             id=couponStatusError
${MSG_QUANTITY_BOUNDARY}        id=quantityBoundaryError

# --- Summary Indicators ---
${LBL_SUBTOTAL}                 id=lblSubtotal
${LBL_DISCOUNT}                 id=lblDiscount
${LBL_VAT}                      id=lblVat
${LBL_TOTAL}                    id=lblTotal

# --- Confirmation View ---
${SEC_CONFIRMATION}             id=confirmationSection
${LBL_ORDER_STATUS}             id=lblOrderStatus
${LBL_ORDER_ID}                 id=lblOrderId
${LBL_CONFIRMED_CUSTOMER}       id=lblConfirmedCustomer
${BTN_RESET_ORDER}              id=btnResetOrder
${LBL_CONFIRMED_COURSE}         id=lblConfirmedCourse