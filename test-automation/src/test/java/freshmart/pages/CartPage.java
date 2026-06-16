package freshmart.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Cart page ({@code /cart.html}).
 */
public class CartPage extends BasePage {

    // TODO: set the real locator value (cart rows)
    @FindBy(css = "TODO_cart_row_css")
    private List<WebElement> cartRows;

    // TODO: set the real locator value (grand total element)
    @FindBy(id = "TODO_cart_total")
    private WebElement cartTotal;

    // TODO: set the real locator value (empty-cart message)
    @FindBy(id = "TODO_empty_cart")
    private WebElement emptyCartMessage;

    // TODO: set the real locator value
    @FindBy(id = "TODO_checkout_btn")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the cart page directly via its URL. */
    public void open() {
        // TODO: implement
    }

    /** {@inheritDoc} Waits until the cart table or empty message is rendered. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** @return the number of distinct line items in the cart. */
    public int getItemCount() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Updates the quantity for the row at {@code rowIndex} (0-based).
     */
    public void updateQuantity(int rowIndex, int newQuantity) {
        // TODO: implement
    }

    /** @return the subtotal text shown for the given row. */
    public String getRowSubtotal(int rowIndex) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** Removes the line item at {@code rowIndex}. */
    public void removeItem(int rowIndex) {
        // TODO: implement
    }

    /** @return the cart grand-total text (e.g. "$12.34"). */
    public String getCartTotal() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** @return true if the empty-cart message is displayed. */
    public boolean isCartEmpty() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** Clicks Proceed to Checkout. */
    public void proceedToCheckout() {
        // TODO: implement
    }
}
