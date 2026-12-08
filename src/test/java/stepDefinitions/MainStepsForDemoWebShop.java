
package stepDefinitions;

import base.BaseTest;
import pages.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

public class MainStepsForDemoWebShop extends BaseTest {

    private WebShopLoginPage webShopLoginPage;
    private HomePage homePage;
    private ProductSearchPage productSearchPage;
    private ShoppingCartPage shoppingCartPage;
    private CheckoutPage checkoutPage;

    // Login

    @Given("user is on the Demo WebShop login page")
    public void user_is_on_the_demo_web_shop_login_page() {

        getWebDriver().get(
                "https://demowebshop.tricentis.com/login"
        );

        webShopLoginPage =
                new WebShopLoginPage(getWebDriver());
    }

    @When("user enters Email and Password and clicks on login button")
    public void user_enters_email_and_password_and_clicks_on_login_button() {

        String email = System.getenv("DEMO_EMAIL");
        String password = System.getenv("DEMO_PASSWORD");

        Assert.assertNotNull(
                email,
                "DEMO_EMAIL environment variable is missing"
        );

        Assert.assertNotNull(
                password,
                "DEMO_PASSWORD environment variable is missing"
        );

        webShopLoginPage.loginToWebShop(email, password);
    }

    @Then("user should be logged in successfully and sees the logout button")
    public void user_should_be_logged_in_successfully_and_sees_the_logout_button() {

        Assert.assertTrue(
                webShopLoginPage.isLoginSuccessful(),
                "Login was unsuccessful"
        );
    }


    // Homepage

    @Given("the user is on the Demo WebShop homepage")
    public void the_user_is_on_the_demo_web_shop_homepage() {

        homePage = new HomePage(getWebDriver());

        Assert.assertTrue(
                homePage.isUserOnHomePage(),
                "User is not on the homepage"
        );
    }

    @When("the user types the product name into the search field and clicks the search button")
    public void the_user_types_the_product_name_into_the_search_field_and_clicks_the_search_button() {

        homePage.searchForProduct(
                "Digital SLR Camera 12.2 Mpixel"
        );
    }

    @Then("the user should be able to view the product details")
    public void the_user_should_be_able_to_view_the_product_details() {

        String expectedProductName =
                "Digital SLR Camera 12.2 Mpixel";

        Assert.assertTrue(
                homePage.isSearchSuccessful(expectedProductName),
                "Expected product was not found in search results"
        );
    }


    // Product

    @Given("the user is on the product page and clicks on the product link")
    public void the_user_is_on_the_product_page_and_clicks_on_the_product_link() {

        productSearchPage =
                new ProductSearchPage(getWebDriver());

        productSearchPage.clickOnProductLink();
    }

    @When("the user clicks on the add to cart button")
    public void the_user_clicks_on_the_add_to_cart_button() {

        productSearchPage.addToCart();
    }

    @Then("the product should be added to the shopping cart")
    public void the_product_should_be_added_to_the_shopping_cart() {

        shoppingCartPage =
                new ShoppingCartPage(getWebDriver());

        shoppingCartPage.clickOnShoppingCartLink();

        Assert.assertTrue(
                shoppingCartPage.isProductPresent(),
                "Product was not added to the shopping cart"
        );
    }


    // Shopping Cart

    @Given("the user is on the shopping cart page")
    public void the_user_is_on_the_shopping_cart_page() {

        shoppingCartPage =
                new ShoppingCartPage(getWebDriver());

        Assert.assertTrue(
                shoppingCartPage.isUserOnShoppingCartPage(),
                "User is not on the shopping cart page"
        );
    }

    @When("the user accepts terms of service and clicks on checkout")
    public void the_user_accepts_terms_of_service_and_clicks_on_checkout() {

        shoppingCartPage.acceptTermsOfServiceAndClickCheckout();
    }

    @Then("the user should be redirected to the checkout page")
    public void the_user_should_be_redirected_to_the_checkout_page() {

        checkoutPage =
                new CheckoutPage(getWebDriver());

        Assert.assertTrue(
                checkoutPage.isUserOnCheckoutPage(),
                "User was not redirected to the checkout page"
        );
    }


    // Checkout

    @Given("the user is on the checkout page")
    public void the_user_is_on_the_checkout_page() {

        checkoutPage =
                new CheckoutPage(getWebDriver());

        Assert.assertTrue(
                checkoutPage.isUserOnCheckoutPage(),
                "User is not on the checkout page"
        );
    }

    @When("the user selects {string} payment mode and clicks on confirm order")
    public void the_user_selects_payment_mode_and_clicks_on_confirm_order(
            String paymentMode) {

        checkoutPage.clickOnBillingAddressContinueButton();

        checkoutPage.clickOnPickUpInStoreCheckbox();

        checkoutPage.clickOnShippingAddressContinueButton();

        checkoutPage.selectPaymentMode(paymentMode);

        checkoutPage.clickOnPaymentMethodContinueButton();

        checkoutPage.clickOnPaymentInfoContinueButton();

        checkoutPage.clickOnConfirmOrderButton();
    }

    @Then("the order should be confirmed and prints the invoice")
    public void the_order_should_be_confirmed_and_prints_the_invoice() {

        Assert.assertTrue(
                checkoutPage.isOrderConfirmed(),
                "Order confirmation failed"
        );

        checkoutPage.clickOnOrderCompletedContinueButton();

        checkoutPage.downloadInvoice();
    }

}
