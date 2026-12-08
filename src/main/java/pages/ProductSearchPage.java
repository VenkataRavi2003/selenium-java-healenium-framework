
package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductSearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public ProductSearchPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath = "//h2[@class='product-title']/a[contains(normalize-space(), 'Digital SLR Camera 12.2 Mpixel')]")
    private WebElement productLink;

    @FindBy(id = "add-to-cart-button-18")
    private WebElement addToCartButton;

    @FindBy(id = "add-to-wishlist-button-18")
    private WebElement addToWishlistButton;


    // Click on product link
    public void clickOnProductLink() {

        wait.until(
                ExpectedConditions.elementToBeClickable(productLink)
        ).click();
    }


    // Add product to shopping cart
    public void addToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();
    }


    // Add product to wishlist
    public void addToWishlist() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToWishlistButton)
        ).click();
    }

}