package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DisableChangePasswordPopup;

import java.util.List;

import static org.junit.Assert.*;

public class CheckoutOverviewPageTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutYourInformationPage checkoutYourInformationPage;
    private HeaderArea headerArea;
    private CheckoutOverviewPage checkoutOverviewPage;

    @Before
    public void setUp() {
        driver = DisableChangePasswordPopup.getChromeSession();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        productsPage = new ProductsPage(driver);
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBikeLight");

        headerArea = new HeaderArea(driver);
        headerArea.clickCartIcon();

        cartPage = new CartPage(driver);
        cartPage.clickAButton("checkoutButton");

        checkoutYourInformationPage = new CheckoutYourInformationPage(driver);
        checkoutYourInformationPage.enterInformationAndClickContinue("Marko", "Stankovic", "1000");

        checkoutOverviewPage = new CheckoutOverviewPage(driver);
    }

    @Test
    public void checkoutOverviewPageContentTest() {
        assertEquals("Checkout: Overview", checkoutOverviewPage.getPageTitleText());

        assertEquals("QTY", checkoutOverviewPage.getPageLabels("quantityLabel"));
        assertEquals("Description", checkoutOverviewPage.getPageLabels("descriptionLabel"));

        assertEquals("Payment Information:", checkoutOverviewPage.getPageLabels("paymentInformationLabel"));
        assertEquals("Shipping Information:", checkoutOverviewPage.getPageLabels("shippingInformationLabel"));
        assertEquals("Price Total", checkoutOverviewPage.getPageLabels("priceTotalLabel"));
    }

    @Test
    public void checkoutOverviewPageButtonsTest() {
        assertEquals("Cancel", checkoutOverviewPage.getButtonText("cancelButton"));
        assertEquals("Finish", checkoutOverviewPage.getButtonText("finishButton"));
    }

    @Test
    public void productsDetailedContentValidationTest() {
        //Sauce Labs Backpack Product
        String sauceLabsBackpackDescription = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";

        assertEquals("Sauce Labs Backpack", checkoutOverviewPage.getProductContentText("sauceLabsBackpackTitle"));
        assertEquals(sauceLabsBackpackDescription, checkoutOverviewPage.getProductContentText("sauceLabsBackpackDescription"));
        assertEquals("$29.99", checkoutOverviewPage.getProductContentText("sauceLabsBackpackPrice"));
        assertEquals("1", checkoutOverviewPage.getProductContentText("sauceLabsBackpackQuantity"));

        //Sauce Labs Bike Light Product
        String sauceLabsBikeLightDescription = "A red light isn't the desired state in testing but it sure helps when riding your bike at night. Water-resistant with 3 lighting modes, 1 AAA battery included.";

        assertEquals("Sauce Labs Bike Light", checkoutOverviewPage.getProductContentText("sauceLabsBikeLightTitle"));
        assertEquals(sauceLabsBikeLightDescription, checkoutOverviewPage.getProductContentText("sauceLabsBikeLightDescription"));
        assertEquals("$9.99", checkoutOverviewPage.getProductContentText("sauceLabsBikeLightPrice"));
        assertEquals("1", checkoutOverviewPage.getProductContentText("sauceLabsBikeLightQuantity"));
    }

    @Test
    public void productsSanityContentValidationTest() {
        List<String> productTitlesList = checkoutOverviewPage.productContent("productsTitles");
        List<String> productDescriptionsList = checkoutOverviewPage.productContent("productsDescriptions");
        List<String> productPricesList = checkoutOverviewPage.productContent("productsPrices");

        assertTrue(checkoutOverviewPage.productContentCheck(productTitlesList));
        assertTrue(checkoutOverviewPage.productContentCheck(productDescriptionsList));
        assertTrue(checkoutOverviewPage.productContentCheck(productPricesList));
    }

    @Test
    public void clickableProductTitleTest() {
        checkoutOverviewPage.clickSauceLabsBackpackProductTitle();

        assertEquals("https://www.saucedemo.com/inventory-item.html?id=4", driver.getCurrentUrl());
    }

    @Test
    public void clickableCancelButtonTest() {
        checkoutOverviewPage.clickAButton("cancelButton");

        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void clickableFinishButtonTest() {
        checkoutOverviewPage.clickAButton("finishButton");

        assertEquals("https://www.saucedemo.com/checkout-complete.html", driver.getCurrentUrl());
        assertFalse(headerArea.isShoppingCartIconBadgeDisplayed());
    }

    @Test
    public void checkoutOverviewInformationTest() {
        assertEquals("SauceCard #31337", checkoutOverviewPage.getInformation("paymentInformation"));

        assertEquals("Free Pony Express Delivery!", checkoutOverviewPage.getInformation("shippingInformation"));
    }

    @Test
    public void validateCheckoutPriceSummaryTest() {
        List<String> productsPricesList = checkoutOverviewPage.productContent("productsPrices");

        assertEquals("Total: $43.18", checkoutOverviewPage.priceTotalCalculation(productsPricesList));

        assertEquals(checkoutOverviewPage.getIndividualOrderSummaryPrices("total"), checkoutOverviewPage.priceTotalCalculation(productsPricesList));
    }

    @Test
    public void itemTotalAndTaxValidationTest() {
        assertEquals("Item total: $39.98", checkoutOverviewPage.getIndividualOrderSummaryPrices("itemTotal"));

        assertEquals("Tax: $3.20", checkoutOverviewPage.getIndividualOrderSummaryPrices("tax"));
    }

    @Test
    public void checkoutOverviewPageUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", checkoutOverviewPage.getFontAndFontSize("pageTitle", "font-family"));
        assertEquals("18px", checkoutOverviewPage.getFontAndFontSize("pageTitle", "font-size"));

        assertEquals("\"DM Mono\", sans-serif", checkoutOverviewPage.getFontAndFontSize("quantityLabel", "font-family"));
        assertEquals("16px", checkoutOverviewPage.getFontAndFontSize("quantityLabel", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutOverviewPage.getFontAndFontSize("descriptionLabel", "font-family"));
        assertEquals("16px", checkoutOverviewPage.getFontAndFontSize("descriptionLabel", "font-size"));
    }

    @Test
    public void checkoutOverviewPageButtonsUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", checkoutOverviewPage.getFontAndFontSize("cancelButton", "font-family"));
        assertEquals("16px", checkoutOverviewPage.getFontAndFontSize("cancelButton", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", checkoutOverviewPage.getFontAndFontSize("finishButton", "font-family"));
        assertEquals("16px", checkoutOverviewPage.getFontAndFontSize("finishButton", "font-size"));
        assertEquals("#132322", checkoutOverviewPage.getColor("finishButton", "color"));
        assertEquals("#3ddc91", checkoutOverviewPage.getColor("finishButton", "background-color"));
    }

    @Test
    public void paymentInformationUIValidationTest() {
        assertEquals("\"DM Mono\", sans-serif", checkoutOverviewPage.getFontAndFontSize("paymentInformationLabel", "font-family"));
        assertEquals("18px", checkoutOverviewPage.getFontAndFontSize("paymentInformationLabel", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", checkoutOverviewPage.getFontAndFontSize("paymentInformation", "font-family"));
        assertEquals("14px", checkoutOverviewPage.getFontAndFontSize("paymentInformation", "font-size"));
    }

    @Test
    public void shippingInformationUIValidationTest() {
        assertEquals("\"DM Mono\", sans-serif", checkoutOverviewPage.getFontAndFontSize("shippingInformationLabel", "font-family"));
        assertEquals("18px", checkoutOverviewPage.getFontAndFontSize("shippingInformationLabel", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", checkoutOverviewPage.getFontAndFontSize("shippingInformation", "font-family"));
        assertEquals("14px", checkoutOverviewPage.getFontAndFontSize("shippingInformation", "font-size"));
    }

    @Test
    public void priceTotalUIValidationTest() {
        assertEquals("\"DM Mono\", sans-serif", checkoutOverviewPage.getFontAndFontSize("priceTotalLabel", "font-family"));
        assertEquals("18px", checkoutOverviewPage.getFontAndFontSize("priceTotalLabel", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutOverviewPage.getFontAndFontSize("itemTotal", "font-family"));
        assertEquals("14px", checkoutOverviewPage.getFontAndFontSize("itemTotal", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutOverviewPage.getFontAndFontSize("tax", "font-family"));
        assertEquals("14px", checkoutOverviewPage.getFontAndFontSize("tax", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutOverviewPage.getFontAndFontSize("total", "font-family"));
        assertEquals("14px", checkoutOverviewPage.getFontAndFontSize("total", "font-size"));
    }

    @Test
    public void productUIValidationTest() {
        assertEquals("\"DM Mono\", sans-serif", checkoutOverviewPage.getFontAndFontSize("productsTitles", "font-family"));
        assertEquals("20px", checkoutOverviewPage.getFontAndFontSize("productsTitles", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", checkoutOverviewPage.getFontAndFontSize("productsDescriptions", "font-family"));
        assertEquals("14px", checkoutOverviewPage.getFontAndFontSize("productsDescriptions", "font-size"));

        assertEquals("\"DM Mono\", sans-serif", checkoutOverviewPage.getFontAndFontSize("productsPrices", "font-family"));
        assertEquals("20px", checkoutOverviewPage.getFontAndFontSize("productsPrices", "font-size"));
    }

    @Test
    public void hoverAndVerifyChangeOfProductTileTest() throws InterruptedException {
        assertEquals("#18583a", checkoutOverviewPage.getColor("sauceLabsBackpackTitle", "color"));
        checkoutOverviewPage.hoverBackpackTitleAction();

        Thread.sleep(600);

        assertEquals("#3ddc91", checkoutOverviewPage.getColor("sauceLabsBackpackTitle", "color"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
