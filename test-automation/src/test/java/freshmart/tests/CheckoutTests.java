package freshmart.tests;

import org.testng.annotations.Test;

/**
 * Tests for the Checkout flow and Order Confirmation.
 * Includes positive, negative and edge-case scenarios.
 */
public class CheckoutTests extends BaseTest {

    // --- Positive ---------------------------------------------------------

    @Test(description = "A complete, valid checkout places the order and shows a confirmation")
    public void completeCheckoutWithValidDetails() {
        // TODO: implement this test
    }

    @Test(description = "Order confirmation shows an order ID, the items and the total paid")
    public void confirmationShowsOrderDetails() {
        // TODO: implement this test
    }

    @Test(description = "Placing an order clears the cart")
    public void placingOrderClearsCart() {
        // TODO: implement this test
    }

    // --- Negative ---------------------------------------------------------

    @Test(description = "Checkout with missing shipping fields is rejected")
    public void checkoutWithMissingShippingFields() {
        // TODO: implement this test
    }

    @Test(description = "Checkout with missing payment fields is rejected")
    public void checkoutWithMissingPaymentFields() {
        // TODO: implement this test
    }

    // --- Edge -------------------------------------------------------------

    @Test(description = "Postal code with letters/invalid format should be rejected (boundary)")
    public void checkoutWithInvalidPostalCode() {
        // TODO: implement this test
    }
}
