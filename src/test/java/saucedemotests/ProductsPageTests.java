package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.HeaderArea;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DisableChangePasswordPopup;

import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

public class ProductsPageTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private HeaderArea headerArea;

    @Before
    public void setUp() {
        driver = DisableChangePasswordPopup.getChromeSession();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        headerArea = new HeaderArea(driver);
        productsPage = new ProductsPage(driver);
    }

    @Test
    public void validateProductsPageTitleTest() {
        assertEquals("Products", productsPage.getProductsPageTitleText());
    }

    @Test
    public void detailedProductsContentValidationTest() {
        String firstProductDescription = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";
        String middleProductDescription = "It's not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";
        String lastProductDescription = "This classic Sauce Labs t-shirt is perfect to wear when cozying up to your keyboard to automate a few tests. Super-soft and comfy ringspun combed cotton.";

        String sauceDemoBaseURL = "https://www.saucedemo.com";
        String firstProductImage = sauceDemoBaseURL + "/static/media/sauce-backpack-1200x1500.0a0b85a385945026062b.jpg";
        String middleProductImage = sauceDemoBaseURL + "/static/media/sauce-pullover-1200x1500.51d7ffaf301e698772c8.jpg";
        String lastProductImage = sauceDemoBaseURL + "/static/media/red-tatt-1200x1500.30dadef477804e54fc7b.jpg";

        List<String> titlesProductList = productsPage.getProductContent("productsTitle");
        List<String> descriptionsProductList = productsPage.getProductContent("productsDescription");
        List<String> pricesProductList = productsPage.getProductContent("productsPrice");
        List<String> imagesProductList = productsPage.getProductImage();
        List<String> addToCartButtonTextList = productsPage.getProductContent("addProductButton");


        //First Product
        assertEquals("Sauce Labs Backpack", titlesProductList.get(0));
        assertEquals(firstProductDescription, descriptionsProductList.get(0));
        assertEquals("$29.99", pricesProductList.get(0));
        assertEquals(firstProductImage, imagesProductList.get(0));
        assertEquals("Add to cart", addToCartButtonTextList.get(0));

        //Middle Product
        assertEquals("Sauce Labs Fleece Jacket", titlesProductList.get(titlesProductList.size()/2));
        assertEquals(middleProductDescription, descriptionsProductList.get(descriptionsProductList.size()/2));
        assertEquals("$49.99", pricesProductList.get(pricesProductList.size()/2));
        assertEquals(middleProductImage, imagesProductList.get(imagesProductList.size()/2));
        assertEquals("Add to cart", addToCartButtonTextList.get(addToCartButtonTextList.size()/2));

        //Last Product
        assertEquals("Test.allTheThings() T-Shirt (Red)", titlesProductList.get(titlesProductList.size()-1));
        assertEquals(lastProductDescription, descriptionsProductList.get(descriptionsProductList.size()-1));
        assertEquals("$15.99", pricesProductList.get(pricesProductList.size()-1));
        assertEquals(lastProductImage, imagesProductList.get(imagesProductList.size()-1));
        assertEquals("Add to cart", addToCartButtonTextList.get(addToCartButtonTextList.size()-1));
    }

    @Test
    public void sanityProductsContentValidationTest() {
        List<String> titlesProductList = productsPage.getProductContent("productsTitle");
        List<String> descriptionsProductList = productsPage.getProductContent("productsDescription");
        List<String> pricesProductList = productsPage.getProductContent("productsPrice");
        List<String> imagesProductList = productsPage.getProductImage();
        List<String> addToCartButtonTextList = productsPage.getProductContent("addProductButton");

        assertTrue(productsPage.contentProductsPage(titlesProductList));
        assertTrue(productsPage.contentProductsPage(descriptionsProductList));
        assertTrue(productsPage.contentProductsPage(pricesProductList));
        assertTrue(productsPage.isProductsImageDisplayed());
        assertTrue(productsPage.contentProductsPage(imagesProductList));
        assertTrue(productsPage.contentProductsPage(addToCartButtonTextList));
    }

    @Test
    public void clickableAddToCartButtonTest() {
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");

        assertFalse(productsPage.isAddToCartButtonDisplayed());
        assertTrue(productsPage.isRemoveButtonDisplayed());
        assertTrue(headerArea.isShoppingCartIconBadgeDisplayed());
    }

    @Test
    public void clickableRemoveButtonTest() {
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");

        assertTrue(productsPage.isRemoveButtonDisplayed());

        productsPage.clickRemoveButton("removeButtonSauceLabsBackpack");

        assertFalse(productsPage.isRemoveButtonDisplayed());
        assertTrue(productsPage.isAddToCartButtonDisplayed());
        assertFalse(headerArea.isShoppingCartIconBadgeDisplayed());
    }

    @Test
    public void clickableProductTitleTest() {
        productsPage.clickProductAction("sauceLabsBackpackProductTitle");

        assertEquals("https://www.saucedemo.com/inventory-item.html?id=4", driver.getCurrentUrl());
    }

    @Test
    public void clickableProductPictureTest() {
        productsPage.clickProductAction("sauceLabsBackpackProductPicture");

        assertEquals("https://www.saucedemo.com/inventory-item.html?id=4", driver.getCurrentUrl());
    }

    @Test
    public void clickableDropDownMenuTest() {
        productsPage.clickDropDownMenu();
    }

    @Test
    public void dropDownMenuContentValidationTest() {
        assertEquals("Name (A to Z)", productsPage.getAllOptionsFromDropDownMenu().get(0).getText());
        assertEquals("Name (Z to A)", productsPage.getAllOptionsFromDropDownMenu().get(1).getText());
        assertEquals("Price (low to high)", productsPage.getAllOptionsFromDropDownMenu().get(2).getText());
        assertEquals("Price (high to low)", productsPage.getAllOptionsFromDropDownMenu().get(3).getText());
    }

    @Test
    public void selectablePriceHighToLowDropDownMenuTest() {
        productsPage.selectDropDownMenuOption(3);

        assertEquals("Price (high to low)", productsPage.getFirstDropDownMenuOptionText());
        assertTrue(productsPage.areAllProductsDescending());
    }

    @Test
    public void selectablePriceLowToHighDropDownMenuTest() {
        productsPage.selectDropDownMenuOption(2);

        assertEquals("Price (low to high)", productsPage.getFirstDropDownMenuOptionText());
        assertTrue(productsPage.areAllProductsAscending());
    }

    @Test
    public void selectableZToADropDownMenuTest() {
        List<String> initialList = productsPage.getProductContent("productsTitle");
        productsPage.selectDropDownMenuOption(1);

        List<String> sortedList = productsPage.getProductContent("productsTitle");

        Collections.reverse(initialList);

        assertEquals(initialList, sortedList);
    }

    @Test
    public void selectableAToZDropDownMenuTest() {
        productsPage.selectDropDownMenuOption(1);
        List<String> initialZToAList = productsPage.getProductContent("productsTitle");

        productsPage.selectDropDownMenuOption(0);
        List<String> sortedAToZList = productsPage.getProductContent("productsTitle");

        Collections.reverse(initialZToAList);

        assertEquals(initialZToAList, sortedAToZList);
    }

    @Test
    public void validateChangingOfTheNumberInTheBadgeCartIconTest() {
        //Pre-added
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");
        assertEquals(1, headerArea.getShoppingCartIconBadgeNumber());

        //Add one more product - validate change of the number from 1 to 2
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBikeLight");
        assertEquals(2, headerArea.getShoppingCartIconBadgeNumber());

        //Remove one product - validate change of the number from 2 to 1
        productsPage.clickRemoveButton("removeButtonSauceLabsBikeLight");
        assertEquals(1, headerArea.getShoppingCartIconBadgeNumber());
    }

    @Test
    public void productTitleUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", productsPage.getFontAndFontSize("pageTitle", "font-family"));
        assertEquals("18px",productsPage.getFontAndFontSize("pageTitle", "font-size"));
    }

    @Test
    public void productContentUIValidationTest() throws InterruptedException {
        assertEquals("\"DM Mono\", sans-serif", productsPage.getFontAndFontSize("sauceLabsBackpackTitle", "font-family"));
        assertEquals("20px",productsPage.getFontAndFontSize("sauceLabsBackpackTitle", "font-size"));
        assertEquals("#18583a", productsPage.getColor("sauceLabsBackpackTitle","color"));

        productsPage.sauceLabsBackpackTitleHoverAction();

        Thread.sleep(1000);
        assertEquals("#3ddc91", productsPage.getColor("sauceLabsBackpackTitle","color"));


        assertEquals("\"DM Sans\", sans-serif", productsPage.getFontAndFontSize("sauceLabsBackpackDescription", "font-family"));
        assertEquals("14px",productsPage.getFontAndFontSize("sauceLabsBackpackDescription", "font-size"));

        assertEquals("\"DM Mono\", sans-serif", productsPage.getFontAndFontSize("sauceLabsBackpackPrice", "font-family"));
        assertEquals("20px",productsPage.getFontAndFontSize("sauceLabsBackpackPrice", "font-size"));
    }

    @Test
    public void addButtonUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", productsPage.getFontAndFontSize("addProductButtonSauceLabsBackpack", "font-family"));
        assertEquals("16px",productsPage.getFontAndFontSize("addProductButtonSauceLabsBackpack", "font-size"));
        assertEquals("#132322", productsPage.getColor("addProductButtonSauceLabsBackpack", "color"));
        assertEquals("#132322", productsPage.getColor("addProductButtonSauceLabsBackpack", "border-color"));
    }

    @Test
    public void removeButtonUIAndValidateUIChangeToAddToCartButtonTest() throws InterruptedException {
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");
        Thread.sleep(600);
        assertEquals("\"DM Sans\", sans-serif", productsPage.getFontAndFontSize("removeButtonSauceLabsBackpack", "font-family"));
        assertEquals("16px",productsPage.getFontAndFontSize("removeButtonSauceLabsBackpack", "font-size"));
        assertEquals("#e2231a", productsPage.getColor("removeButtonSauceLabsBackpack", "color"));
        assertEquals("#e2231a", productsPage.getColor("removeButtonSauceLabsBackpack", "border-color"));

        Thread.sleep(600);
        productsPage.clickRemoveButton("removeButtonSauceLabsBackpack");
        assertEquals("#132322", productsPage.getColor("addProductButtonSauceLabsBackpack", "color"));
        assertEquals("#132322", productsPage.getColor("addProductButtonSauceLabsBackpack", "border-color"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
