package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.HeaderArea;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DisableChangePasswordPopup;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class CartPageTests {

    private WebDriver driver;
    private HeaderArea headerArea;
    private LoginPage loginPage;
    private CartPage cartPage;
    private ProductsPage productsPage;

    @Before
    public void setUp() {
        driver = DisableChangePasswordPopup.getChromeSession();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        productsPage = new ProductsPage(driver);
        headerArea = new HeaderArea(driver);

        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");
        headerArea.clickCartIcon();

        cartPage = new CartPage(driver);
    }

    @Test
    public void cartPageContentValidationTest() {
        assertEquals("Your Cart", cartPage.getCartPageContent("pageTitle"));
        assertEquals("QTY", cartPage.getCartPageContent("quantityText"));
        assertEquals("Description", cartPage.getCartPageContent("descriptionText"));
    }

    @Test
    public void cartPageButtonsContentValidationTest() {
        assertEquals("Continue Shopping", cartPage.getCartPageContent("continueShoppingButton"));
        assertEquals("Checkout", cartPage.getCartPageContent("checkoutButton"));
    }

    @Test
    public void productContentValidationTest() {
        String productDescription = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";

        assertEquals("1", cartPage.getProductContent("quantityNumber"));
        assertEquals("Sauce Labs Backpack", cartPage.getProductContent("productTitle"));
        assertEquals(productDescription, cartPage.getProductContent("productDescription"));
        assertEquals("$29.99", cartPage.getProductContent("productPrice"));
        assertEquals("Remove", cartPage.getProductContent("removeButton"));
    }

    @Test
    public void clickableCheckoutButtonTest() {
        cartPage.clickAButton("checkoutButton");

        assertEquals("https://www.saucedemo.com/checkout-step-one.html", driver.getCurrentUrl());
    }

    @Test
    public void clickableContinueShoppingButtonTest() {
        cartPage.clickAButton("continueShoppingButton");

        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void clickableRemoveButtonTest() {
        cartPage.clickAButton("removeButton");

        assertFalse(cartPage.isProductInCartPage());
        assertFalse(headerArea.isShoppingCartIconBadgeDisplayed());
    }

    public void preAddAProductHelperMethod() {
        cartPage.clickAButton("continueShoppingButton");
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBikeLight");
    }

    @Test
    public void validateSubstractionOfTheNumberInTheBadgeCartIconTest() {
        //Pre-added product
        preAddAProductHelperMethod();

        assertEquals(2, headerArea.getShoppingCartIconBadgeNumber());

        //Get back to cart page
        headerArea.clickCartIcon();

        //Remove the product added from the Before method - validate change of the number from 2 to 1
        cartPage.clickAButton("removeButton");
        assertEquals(1, headerArea.getShoppingCartIconBadgeNumber());
    }

    @Test
    public void clickableProductTitleTest() {
        cartPage.clickProductTitle();

        assertEquals("https://www.saucedemo.com/inventory-item.html?id=4", driver.getCurrentUrl());
    }

    @Test
    public void cartPageContentUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", cartPage.getFontAndFontSize("pageTitle", "font-family"));
        assertEquals("18px",cartPage.getFontAndFontSize("pageTitle","font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", cartPage.getFontAndFontSize("descriptionText", "font-family"));
        assertEquals("16px",cartPage.getFontAndFontSize("descriptionText","font-size"));

        assertEquals("\"DM Mono\", sans-serif", cartPage.getFontAndFontSize("quantityText", "font-family"));
        assertEquals("16px",cartPage.getFontAndFontSize("quantityText","font-size"));
    }

    @Test
    public void cartPageButtonsUIContentValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", cartPage.getFontAndFontSize("checkoutButton", "font-family"));
        assertEquals("16px",cartPage.getFontAndFontSize("checkoutButton","font-size"));
        assertEquals("#132322", cartPage.getColor("checkoutButton", "color"));
        assertEquals("#3ddc91", cartPage.getColor("checkoutButton", "background-color"));

        assertEquals("\"DM Sans\", sans-serif", cartPage.getFontAndFontSize("continueShoppingButton", "font-family"));
        assertEquals("16px",cartPage.getFontAndFontSize("continueShoppingButton","font-size"));
    }

    @Test
    public void productContentUIValidationTest() {
        assertEquals("\"DM Mono\", sans-serif", cartPage.getFontAndFontSize("productTitle", "font-family"));
        assertEquals("20px", cartPage.getFontAndFontSize("productTitle", "font-size"));
        assertEquals("#18583a", cartPage.getColor("productTitle", "color"));

        cartPage.hoverOverProductTitleAction();
        assertEquals("#3ddc91",cartPage.getColor("productTitle", "color"));

        assertEquals("\"DM Sans\", sans-serif", cartPage.getFontAndFontSize("productDescription", "font-family"));
        assertEquals("14px", cartPage.getFontAndFontSize("productDescription", "font-size"));

        assertEquals("\"DM Mono\", sans-serif", cartPage.getFontAndFontSize("productPrice", "font-family"));
        assertEquals("20px", cartPage.getFontAndFontSize("productPrice", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", cartPage.getFontAndFontSize("quantityNumber", "font-family"));
        assertEquals("14px", cartPage.getFontAndFontSize("quantityNumber", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", cartPage.getFontAndFontSize("removeButton", "font-family"));
        assertEquals("16px", cartPage.getFontAndFontSize("removeButton", "font-size"));
        assertEquals("#e2231a", cartPage.getColor("removeButton", "color"));
        assertEquals("#e2231a", cartPage.getColor("removeButton", "border-color"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
