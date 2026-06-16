package freshmart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Product Detail page ({@code /product.html?id=...}).
 */
public class ProductDetailPage extends BasePage {

    // TODO: set the real locator value
    @FindBy(id = "TODO_product_name")
    private WebElement productName;

    // TODO: set the real locator value
    @FindBy(id = "TODO_product_price")
    private WebElement productPrice;

    // TODO: set the real locator value
    @FindBy(id = "TODO_stock_count")
    private WebElement stockCount;

    // TODO: set the real locator value (the "In Stock" / "Out of Stock" label)
    @FindBy(id = "TODO_stock_status")
    private WebElement stockStatus;

    // TODO: set the real locator value (quantity number input)
    @FindBy(id = "TODO_quantity")
    private WebElement quantityInput;

    // TODO: set the real locator value
    @FindBy(id = "TODO_add_to_cart_btn")
    private WebElement addToCartButton;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the detail page for a specific product id. */
    public void open(int productId) {
        // TODO: implement
    }

    /** {@inheritDoc} Waits until the product detail content is rendered. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** @return the product name shown on the page. */
    public String getProductName() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** @return the displayed stock status text (e.g. "In Stock"). */
    public String getStockStatus() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** @return the numeric stock count shown on the page. */
    public int getStockCount() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** Sets the quantity selector to the supplied value. */
    public void setQuantity(int quantity) {
        // TODO: implement
    }

    /** Clicks the Add to Cart button once. */
    public void clickAddToCart() {
        // TODO: implement
    }

    /**
     * Clicks Add to Cart the given number of times in quick succession
     * (useful for exercising rapid double-click behaviour).
     */
    public void addToCartTimes(int times) {
        // TODO: implement
    }
}
