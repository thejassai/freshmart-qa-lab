package freshmart.tests;

import org.testng.annotations.Test;

/**
 * Tests for the Cart page (add, update quantity, remove, totals, badge).
 * Includes positive, negative and edge-case scenarios.
 */
public class CartTests extends BaseTest {

    // --- Positive ---------------------------------------------------------

    @Test(description = "Adding a product from the detail page shows it in the cart")
    public void addProductToCart() {
        // TODO: implement this test
    }

    @Test(description = "Updating a line quantity updates the cart total")
    public void updatingQuantityUpdatesTotal() {
        // TODO: implement this test
    }

    @Test(description = "Removing an item removes it from the cart")
    public void removeItemFromCart() {
        // TODO: implement this test
    }

    // --- Negative ---------------------------------------------------------

    @Test(description = "Quantity of zero or a negative number should be rejected")
    public void quantityCannotBeZeroOrNegative() {
        // TODO: implement this test
    }

    @Test(description = "Adding the same product twice should increment quantity, not duplicate the line")
    public void addingSameProductTwiceIncrementsQuantity() {
        // TODO: implement this test
    }

    // --- Edge -------------------------------------------------------------

    @Test(description = "Removing all items empties the cart and resets the navbar badge to 0")
    public void removingAllItemsResetsBadge() {
        // TODO: implement this test
    }
}
