package freshmart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Login page ({@code /login.html}).
 */
public class LoginPage extends BasePage {

    // TODO: set the real locator value
    @FindBy(id = "TODO_email")
    private WebElement emailField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_password")
    private WebElement passwordField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_login_btn")
    private WebElement loginButton;

    // TODO: set the real locator value (success/error message container)
    @FindBy(id = "TODO_message")
    private WebElement messageBox;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the login page directly via its URL. */
    public void open() {
        // TODO: implement
    }

    /** {@inheritDoc} Waits until the login form is ready for input. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** Types the supplied email into the email field. */
    public void enterEmail(String email) {
        // TODO: implement
    }

    /** Types the supplied password into the password field. */
    public void enterPassword(String password) {
        // TODO: implement
    }

    /** Clicks the Login button. */
    public void clickLogin() {
        // TODO: implement
    }

    /**
     * Convenience flow: enter email + password and submit.
     */
    public void login(String email, String password) {
        // TODO: implement
    }

    /**
     * @return the text currently shown in the message box (error or success).
     */
    public String getMessage() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
