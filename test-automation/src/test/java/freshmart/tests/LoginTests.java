package freshmart.tests;

import org.testng.annotations.Test;

/**
 * Tests for the Login page.
 * Includes positive, negative and edge-case scenarios.
 */
public class LoginTests extends BaseTest {

    // --- Positive ---------------------------------------------------------

    @Test(description = "Valid credentials log the user in and redirect to products")
    public void loginWithValidCredentials() {
        // TODO: implement this test
    }

    @Test(description = "Navbar shows Logout state after a successful login")
    public void navbarReflectsLoggedInState() {
        // TODO: implement this test
    }

    @Test(description = "Logout ends the session and returns the user to login")
    public void logoutEndsSession() {
        // TODO: implement this test
    }

    // --- Negative ---------------------------------------------------------

    @Test(description = "Login with a wrong password shows an error message")
    public void loginWithWrongPassword() {
        // TODO: implement this test
    }

    @Test(description = "Login with an unregistered email shows an error message")
    public void loginWithUnregisteredEmail() {
        // TODO: implement this test
    }

    // --- Edge -------------------------------------------------------------

    @Test(description = "Submitting the login form with both fields empty is blocked")
    public void loginWithEmptyFields() {
        // TODO: implement this test
    }
}
