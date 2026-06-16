package freshmart.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import freshmart.utils.ConfigReader;

/**
 * Base class for all Page Objects.
 *
 * <p>Holds the shared {@link WebDriver} + {@link WebDriverWait}, initialises
 * {@code @FindBy} fields via {@link PageFactory}, and defines the
 * {@link #waitForPageLoad()} contract every page must implement.</p>
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * @param driver the active WebDriver; PageFactory wires up the {@code @FindBy}
     *               elements declared on the concrete page.
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(ConfigReader.getInt("explicitWait", 15)));
        PageFactory.initElements(driver, this);
    }

    /**
     * Blocks until the page's key elements are present/visible so that callers
     * can safely interact with it.
     *
     * <p>Each concrete page must implement this against its own landmark
     * element(s).</p>
     */
    public abstract void waitForPageLoad();

    /**
     * Navigates the browser to {@code baseUrl + path}.
     *
     * @param path the relative path (e.g. {@code "/login.html"})
     */
    protected void open(String path) {
        driver.get(ConfigReader.getBaseUrl() + path);
    }
}
