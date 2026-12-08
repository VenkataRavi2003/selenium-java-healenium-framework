
package pages;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class ShoppingCartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public ShoppingCartPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath = "(//span[@class='cart-label'])[1]")
    private WebElement shoppingCartLink;

    @FindBy(id = "termsofservice")
    private WebElement termsOfServiceCheckbox;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(xpath = "//table[contains(@class,'cart')]//tr[contains(@class,'cart-item-row')]")
    private WebElement cartProduct;


    // Navigate to shopping cart
    public void clickOnShoppingCartLink() {

        wait.until(
                ExpectedConditions.elementToBeClickable(shoppingCartLink)
        ).click();
    }


    // Verify shopping cart page
    public boolean isUserOnShoppingCartPage() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOf(termsOfServiceCheckbox)
            );

            return driver.getCurrentUrl().contains("/cart");

        } catch (TimeoutException e) {

            return false;
        }
    }


    // Verify product is present in shopping cart
    public boolean isProductPresent() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOf(cartProduct)
            ).isDisplayed();

        } catch (TimeoutException e) {

            return false;
        }
    }


    // Accept terms and conditions and click checkout
    public void acceptTermsOfServiceAndClickCheckout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(termsOfServiceCheckbox)
        );

        if (!termsOfServiceCheckbox.isSelected()) {
            termsOfServiceCheckbox.click();
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton)
        ).click();
    }

}