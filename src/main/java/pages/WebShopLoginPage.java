
package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class WebShopLoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public WebShopLoginPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(id = "Email")
    private WebElement emailField;

    @FindBy(id = "Password")
    private WebElement passwordField;

    @FindBy(css = "input.button-1.login-button")
    private WebElement loginButton;

    @FindBy(css = "a.ico-logout")
    private WebElement logoutButton;


    // Enter email and password and click login
    public void loginToWebShop(String email, String password) {

        wait.until(
                ExpectedConditions.visibilityOf(emailField)
        ).clear();

        emailField.sendKeys(email);

        wait.until(
                ExpectedConditions.visibilityOf(passwordField)
        ).clear();

        passwordField.sendKeys(password);

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }


    // Verify successful login
    public boolean isLoginSuccessful() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOf(logoutButton)
            ).isDisplayed();

        } catch (TimeoutException e) {

            return false;
        }
    }

}