package freshmart.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import freshmart.utils.ConfigReader;
import freshmart.utils.DriverManager;

/**
 * Base class for all test classes.
 *
 * <p>Owns the per-test WebDriver lifecycle: a fresh browser is started before
 * each test method and quit afterwards.</p>
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    /**
     * Starts a fresh WebDriver and navigates to the base URL before each test.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        baseUrl = ConfigReader.getBaseUrl();
        driver.get(baseUrl);
    }

    /**
     * Quits the WebDriver after each test method, even on failure.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
