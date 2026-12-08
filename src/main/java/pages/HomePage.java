
package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public HomePage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(id = "small-searchterms")
    private WebElement searchField;

    @FindBy(css = "input.button-1.search-box-button")
    private WebElement searchButton;

    @FindBy(css = "div.search-results")
    private WebElement searchResult;


    // Verify user is on homepage
    public boolean isUserOnHomePage() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOf(searchField)
            ).isDisplayed();

        } catch (TimeoutException e) {

            return false;
        }
    }


    // Search for a product
    public void searchForProduct(String productName) {

        wait.until(
                ExpectedConditions.visibilityOf(searchField)
        ).clear();

        searchField.sendKeys(productName);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();
    }


    // Verify search results are displayed
    public boolean isSearchSuccessful(String expectedProductName) {

        try {

            wait.until(
                    ExpectedConditions.visibilityOf(searchResult)
            );

            return searchResult.getText()
                    .contains(expectedProductName);

        } catch (TimeoutException e) {

            return false;
        }
    }

}