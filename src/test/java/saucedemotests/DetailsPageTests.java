package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.DetailsPage;
import pages.HeaderArea;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DisableChangePasswordPopup;

import static org.junit.Assert.*;

public class DetailsPageTests {

    private WebDriver driver;
    private DetailsPage detailsPage;
    private ProductsPage productsPage;
    private LoginPage loginPage;
    private HeaderArea headerArea;

    @Before
    public void setUp() {
        driver = DisableChangePasswordPopup.getChromeSession();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        productsPage = new ProductsPage(driver);
        productsPage.clickProductAction("sauceLabsBackpackProductTitle");

        headerArea = new HeaderArea(driver);
        detailsPage = new DetailsPage(driver);
    }

    @Test
    public void clickableBackToProductsButtonTest() {
        detailsPage.clickBackToProductsButton();

        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void backToProductsButtonTextValidationTest() {
        assertEquals("Back to products", detailsPage.getProductsContent("backToProductsButton"));
    }

    @Test
    public void productContentValidationTest() {
        String productsDescription = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";
        String productsImage = "https://www.saucedemo.com/static/media/sauce-backpack-1200x1500.0a0b85a385945026062b.jpg";

        assertEquals("Sauce Labs Backpack", detailsPage.getProductsContent("productTitle"));
        assertEquals(productsDescription, detailsPage.getProductsContent("productDescription"));
        assertEquals("$29.99", detailsPage.getProductsContent("productPrice"));
        assertEquals(productsImage, detailsPage.getProductsImage());
        assertEquals("Add to cart", detailsPage.getProductsContent("addToCartButton"));
    }

    @Test
    public void clickableAddToCartButton() {
        detailsPage.clickAddToCartButton();

        assertFalse(detailsPage.isAddToCartButtonDisplayed());
        assertTrue(detailsPage.isRemoveButtonDisplayed());
        assertTrue(headerArea.isShoppingCartIconBadgeDisplayed());
    }

    @Test
    public void clickableRemoveButton() {
        detailsPage.clickAddToCartButton();
        assertTrue(detailsPage.isRemoveButtonDisplayed());

        detailsPage.clickRemoveButton();

        assertFalse(headerArea.isShoppingCartIconBadgeDisplayed());
        assertTrue(detailsPage.isAddToCartButtonDisplayed());
        assertFalse(detailsPage.isRemoveButtonDisplayed());
    }

    public void preAddAProductHelperMethod() {
        detailsPage.clickBackToProductsButton();
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBikeLight");
    }

    public void addAProductFromDetailsPageHelperMethod() {
        productsPage.clickProductAction("sauceLabsBackpackProductTitle");
        detailsPage.clickAddToCartButton();
    }

    @Test
    public void validateChangingOfTheNumberInTheBadgeCartIconTest() {
        //Pre-added product
        preAddAProductHelperMethod();
        assertEquals(1, headerArea.getShoppingCartIconBadgeNumber());

        //Add one more product from details page - validate change of the number from 1 to 2
        addAProductFromDetailsPageHelperMethod();
        assertEquals(2, headerArea.getShoppingCartIconBadgeNumber());

        //Remove the product added from details page - validate change of the number from 2 to 1
        detailsPage.clickRemoveButton();
        assertEquals(1, headerArea.getShoppingCartIconBadgeNumber());
    }

    @Test
    public void backToProductsButtonUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", detailsPage.getFontAndFontSize("backToProductsButton","font-family"));
        assertEquals("16px",detailsPage.getFontAndFontSize("backToProductsButton", "font-size"));
        assertEquals("#18583a", detailsPage.getColor("backToProductsButton", "color"));

        detailsPage.hoverBackToProductsButtonAction();
        assertEquals("#3ddc91", detailsPage.getColor("backToProductsButton", "color"));
    }

    @Test
    public void productsContentUIValidation() {
        assertEquals("\"DM Mono\", sans-serif", detailsPage.getFontAndFontSize("productTitle", "font-family"));
        assertEquals("20px", detailsPage.getFontAndFontSize("productTitle", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", detailsPage.getFontAndFontSize("productDescription", "font-family"));
        assertEquals("14px", detailsPage.getFontAndFontSize("productDescription", "font-size"));

        assertEquals("\"DM Mono\", sans-serif", detailsPage.getFontAndFontSize("productPrice", "font-family"));
        assertEquals("20px", detailsPage.getFontAndFontSize("productPrice", "font-size"));
    }

    @Test
    public void addButtonUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", detailsPage.getFontAndFontSize("addToCartButton","font-family"));
        assertEquals("16px",detailsPage.getFontAndFontSize("addToCartButton", "font-size"));
        assertEquals("#132322", detailsPage.getColor("addToCartButton", "color"));
        assertEquals("#132322", detailsPage.getColor("addToCartButton", "border-color"));
    }
    @Test
    public void removeButtonUIAndValidateUIChangeToAddToCartButtonTest() {
        detailsPage.clickAddToCartButton();
        assertEquals("\"DM Sans\", sans-serif", detailsPage.getFontAndFontSize("removeButton", "font-family"));
        assertEquals("16px",detailsPage.getFontAndFontSize("removeButton", "font-size"));
        assertEquals("#e2231a", detailsPage.getColor("removeButton", "color"));
        assertEquals("#e2231a", detailsPage.getColor("removeButton", "border-color"));

        detailsPage.clickRemoveButton();
        assertEquals("#132322", detailsPage.getColor("addToCartButton", "color"));
        assertEquals("#132322", detailsPage.getColor("addToCartButton", "border-color"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
