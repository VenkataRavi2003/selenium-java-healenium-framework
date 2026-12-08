
package base;

import java.time.Duration;

import com.epam.healenium.SelfHealingDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected static SelfHealingDriver driver;

    // Initialize WebDriver
    public static void initializeWebDriver() {

        // Prevent duplicate browser initialization
        if (driver != null) {
            return;
        }

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Create browser instance
        WebDriver delegate = new ChromeDriver();

        // Initialize Healenium SelfHealingDriver
        driver = SelfHealingDriver.create(delegate);

        // Maximize browser window
        driver.manage().window().maximize();

        // Disable implicit wait
        // Explicit waits will be used in Page Classes
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);

        // Set page load timeout
        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(30));

        // Set JavaScript execution timeout
        driver.manage().timeouts()
                .scriptTimeout(Duration.ofSeconds(30));
    }

    // Get WebDriver instance
    public static WebDriver getWebDriver() {
        return driver;
    }

    // Close browser and release resources
    public static void quitWebDriver() {

        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }
}
