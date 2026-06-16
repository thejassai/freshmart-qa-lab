package freshmart.tests;

import org.testng.annotations.Test;

/**
 * Tests for the Product Listing and Product Detail pages
 * (filter, search, sort, stock display).
 * Includes positive, negative and edge-case scenarios.
 */
public class ProductTests extends BaseTest {

    // --- Positive ---------------------------------------------------------

    @Test(description = "Product listing displays all 12 seeded products")
    public void listingShowsAllProducts() {
        // TODO: implement this test
    }

    @Test(description = "Filtering by a category shows only that category's products")
    public void filterByCategory() {
        // TODO: implement this test
    }

    @Test(description = "Searching by a product name returns the matching product")
    public void searchByProductName() {
        // TODO: implement this test
    }

    // --- Negative ---------------------------------------------------------

    @Test(description = "Searching for a non-existent product shows no results")
    public void searchWithNoMatches() {
        // TODO: implement this test
    }

    @Test(description = "Case-insensitive search: lowercase term should match a capitalised name")
    public void searchIsCaseInsensitive() {
        // TODO: implement this test
    }

    // --- Edge -------------------------------------------------------------

    @Test(description = "Sort by Price Low-to-High orders products numerically; "
            + "out-of-stock product detail shows correct availability")
    public void sortByPriceAndStockEdgeCases() {
        // TODO: implement this test
    }
}
