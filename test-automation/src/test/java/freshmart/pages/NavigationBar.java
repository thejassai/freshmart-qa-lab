package freshmart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the navigation bar present on every page
 * (Logo, Products, Cart + count badge, Login/Logout).
 */
public class NavigationBar extends BasePage {

    // TODO: set the real locator value
    @FindBy(id = "TODO_logo")
    private WebElement logo;

    // TODO: set the real locator value
    @FindBy(id = "TODO_nav_products")
    private WebElement productsLink;

    // TODO: set the real locator value
    @FindBy(id = "TODO_nav_cart")
    private WebElement cartLink;

    // TODO: set the real locator value (the small count badge next to "Cart")
    @FindBy(id = "TODO_cart_badge")
    private WebElement cartBadge;

    // TODO: set the real locator value
    @FindBy(id = "TODO_nav_login")
    private WebElement loginLink;

    // TODO: set the real locator value
    @FindBy(id = "TODO_nav_logout")
    private WebElement logoutLink;

    public NavigationBar(WebDriver driver) {
        super(driver);
    }

    /** {@inheritDoc} Waits until the navbar (logo) is visible. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** Clicks the FreshMart logo. */
    public void clickLogo() {
        // TODO: implement
    }

    /** Clicks the Products navigation link. */
    public void goToProducts() {
        // TODO: implement
    }

    /** Clicks the Cart navigation link. */
    public void goToCart() {
        // TODO: implement
    }

    /**
     * Reads the numeric value shown on the cart count badge.
     *
     * @return the badge count as an int
     */
    public int getCartBadgeCount() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /** Clicks the Login link. */
    public void clickLogin() {
        // TODO: implement
    }

    /** Clicks the Logout link. */
    public void clickLogout() {
        // TODO: implement
    }

    /**
     * @return true if a logged-in session is reflected in the navbar
     *         (Logout link visible), false otherwise.
     */
    public boolean isUserLoggedIn() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
