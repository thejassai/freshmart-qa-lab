package freshmart.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the Registration page ({@code /register.html}).
 */
public class RegisterPage extends BasePage {

    // TODO: set the real locator value
    @FindBy(id = "TODO_full_name")
    private WebElement fullNameField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_email")
    private WebElement emailField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_password")
    private WebElement passwordField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_confirm_password")
    private WebElement confirmPasswordField;

    // TODO: set the real locator value
    @FindBy(id = "TODO_register_btn")
    private WebElement registerButton;

    // TODO: set the real locator value (success/error message container)
    @FindBy(id = "TODO_message")
    private WebElement messageBox;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the registration page directly via its URL. */
    public void open() {
        // TODO: implement
    }

    /** {@inheritDoc} Waits until the registration form is ready for input. */
    @Override
    public void waitForPageLoad() {
        // TODO: implement
    }

    /** Types into the Full Name field. */
    public void enterFullName(String fullName) {
        // TODO: implement
    }

    /** Types into the Email field. */
    public void enterEmail(String email) {
        // TODO: implement
    }

    /** Types into the Password field. */
    public void enterPassword(String password) {
        // TODO: implement
    }

    /** Types into the Confirm Password field. */
    public void enterConfirmPassword(String confirmPassword) {
        // TODO: implement
    }

    /** Clicks the Register button. */
    public void clickRegister() {
        // TODO: implement
    }

    /**
     * Convenience flow: fill every field and submit the form.
     */
    public void register(String fullName, String email, String password, String confirmPassword) {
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
