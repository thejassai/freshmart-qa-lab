package freshmart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Checkout page ({@code /checkout.html}).
 */
public class CheckoutPage extends BasePage {

    // --- Shipping ---------------------------------------------------------
    // TODO: set the real locator value
    @FindBy(id = "TODO_ship_name")
    private WebElement nameField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_ship_address")
    private WebElement addressField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_ship_city")
    private WebElement cityField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_ship_postal")
    private WebElement postalCodeField;

    // --- Payment ----------------------------------------------------------
    // TODO: set the real locator value
    @FindBy(id = "TODO_card_number")
    private WebElement cardNumberField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_card_expiry")
    private WebElement expiryField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_card_cvv")
    private WebElement cvvField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_place_order_btn")
    private WebElement placeOrderButton;

    // TODO: set the real locator value (validation message container)
    @FindBy(id = "TODO_message")
    private WebElement messageBox;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the checkout page directly via its URL. */
    public void open() {
        // TODO: implement
    }

    /** {@inheritDoc} Waits until the checkout form is ready for input. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** Fills the four shipping fields. */
    public void fillShipping(String name, String address, String city, String postalCode) {
        // TODO: implement
    }

    /** Fills the three payment fields. */
    public void fillPayment(String cardNumber, String expiry, String cvv) {
        // TODO: implement
    }

    /** Clicks Place Order. */
    public void placeOrder() {
        // TODO: implement
    }

    /** @return the validation/error message text, if any. */
    public String getMessage() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
