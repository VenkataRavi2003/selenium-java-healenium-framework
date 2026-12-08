
package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public CheckoutPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        PageFactory.initElements(driver, this);
    }

    // Locators

    @FindBy(xpath = "(//input[@class='button-1 new-address-next-step-button'])[1]")
    private WebElement billingAddressContinueButton;

    @FindBy(id = "PickUpInStore")
    private WebElement pickUpInStoreCheckbox;

    @FindBy(xpath = "(//input[@class='button-1 new-address-next-step-button'])[2]")
    private WebElement shippingAddressContinueButton;

    @FindBy(id = "paymentmethod_0")
    private WebElement cashOnDeliveryRadioButton;

    @FindBy(id = "paymentmethod_1")
    private WebElement checkMoneyOrderRadioButton;

    @FindBy(id = "paymentmethod_2")
    private WebElement creditCardRadioButton;

    @FindBy(id = "paymentmethod_3")
    private WebElement purchaseOrderRadioButton;

    @FindBy(css = "input.payment-method-next-step-button")
    private WebElement paymentMethodContinueButton;

    @FindBy(css = "input.payment-info-next-step-button")
    private WebElement paymentInfoContinueButton;

    @FindBy(css = "input.confirm-order-next-step-button")
    private WebElement confirmOrderButton;

    @FindBy(xpath = "//strong[contains(text(),'Your order has been successfully processed!')]")
    private WebElement orderConfirmationMessage;

    @FindBy(css = "input.order-completed-continue-button")
    private WebElement orderCompletedContinueButton;

    @FindBy(xpath = "//a[contains(text(),'Orders')]")
    private WebElement ordersLink;

    @FindBy(css = "input.order-details-button")
    private WebElement orderDetailsButton;

    @FindBy(css = "a.pdf-order-button")
    private WebElement downloadInvoiceButton;


    // Verify checkout page
    public boolean isUserOnCheckoutPage() {

        try {

            wait.until(
                    ExpectedConditions.urlContains("checkout")
            );

            return true;

        } catch (TimeoutException e) {

            return false;
        }
    }


    // Continue billing address
    public void clickOnBillingAddressContinueButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        billingAddressContinueButton
                )
        ).click();
    }


    // Select pickup in store
    public void clickOnPickUpInStoreCheckbox() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        pickUpInStoreCheckbox
                )
        );

        if (!pickUpInStoreCheckbox.isSelected()) {
            pickUpInStoreCheckbox.click();
        }
    }


    // Continue shipping address
    public void clickOnShippingAddressContinueButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        shippingAddressContinueButton
                )
        ).click();
    }


    // Select payment mode
    public void selectPaymentMode(String paymentMode) {

        WebElement paymentModeElement;

        switch (paymentMode.trim().toLowerCase()) {

            case "cashondelivery":
                paymentModeElement = cashOnDeliveryRadioButton;
                break;

            case "checkmoneyorder":
                paymentModeElement = checkMoneyOrderRadioButton;
                break;

            case "creditcard":
                paymentModeElement = creditCardRadioButton;
                break;

            case "purchaseorder":
                paymentModeElement = purchaseOrderRadioButton;
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid payment mode: " + paymentMode
                );
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        paymentModeElement
                )
        ).click();
    }


    // Continue payment method
    public void clickOnPaymentMethodContinueButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        paymentMethodContinueButton
                )
        ).click();
    }


    // Continue payment information
    public void clickOnPaymentInfoContinueButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        paymentInfoContinueButton
                )
        ).click();
    }


    // Confirm order
    public void clickOnConfirmOrderButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        confirmOrderButton
                )
        ).click();
    }


    // Verify order confirmation
    public boolean isOrderConfirmed() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOf(
                            orderConfirmationMessage
                    )
            ).isDisplayed();

        } catch (TimeoutException e) {

            return false;
        }
    }


    // Continue after order completion
    public void clickOnOrderCompletedContinueButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        orderCompletedContinueButton
                )
        ).click();
    }


    // Download invoice
    public void downloadInvoice() {

        wait.until(
                ExpectedConditions.elementToBeClickable(ordersLink)
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(orderDetailsButton)
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(downloadInvoiceButton)
        ).click();
    }

}