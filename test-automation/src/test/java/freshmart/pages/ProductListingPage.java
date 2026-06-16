package freshmart.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Product Listing page ({@code /products.html}).
 * Supports category filtering, name search and price sorting.
 */
public class ProductListingPage extends BasePage {

    // TODO: set the real locator value
    @FindBy(id = "TODO_search_input")
    private WebElement searchInput;

    // TODO: set the real locator value
    @FindBy(id = "TODO_search_btn")
    private WebElement searchButton;

    // TODO: set the real locator value (category <select>)
    @FindBy(id = "TODO_category_filter")
    private WebElement categoryFilter;

    // TODO: set the real locator value (sort <select>)
    @FindBy(id = "TODO_sort_select")
    private WebElement sortSelect;

    // TODO: set the real locator value (all product cards)
    @FindBy(css = "TODO_product_card_css")
    private List<WebElement> productCards;

    public ProductListingPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the product listing page directly via its URL. */
    public void open() {
        // TODO: implement
    }

    /** {@inheritDoc} Waits until at least one product card is rendered. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** Types a term into the search box and triggers the search. */
    public void searchFor(String term) {
        // TODO: implement
    }

    /** Selects a category in the filter dropdown. */
    public void filterByCategory(String category) {
        // TODO: implement
    }

    /**
     * Chooses a sort option.
     *
     * @param sortOption e.g. "Price: Low to High" / "Price: High to Low"
     */
    public void sortBy(String sortOption) {
        // TODO: implement
    }

    /**
     * @return the number of product cards currently displayed.
     */
    public int getProductCount() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return the visible product names, in display order.
     */
    public List<String> getProductNames() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return the visible product prices, in display order.
     */
    public List<Double> getProductPrices() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** Opens the detail page for the product with the given name. */
    public void openProduct(String productName) {
        // TODO: implement
    }
}
