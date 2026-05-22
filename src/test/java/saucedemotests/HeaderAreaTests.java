package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HeaderArea;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DisableChangePasswordPopup;

import static org.junit.Assert.*;

public class HeaderAreaTests {

    private WebDriver driver;
    private HeaderArea headerArea;
    private LoginPage loginPage;
    private ProductsPage productsPage;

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
    public void pageTitleValidationTest() {
        assertEquals("Swag Labs", headerArea.getHeaderAreaTitleText());
    }

    @Test
    public void burgerMenuContentValidationTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        assertEquals("All Items", headerArea.getBurgerMenuOptionsText("allItems"));
        assertEquals("About", headerArea.getBurgerMenuOptionsText("about"));
        assertEquals("Logout", headerArea.getBurgerMenuOptionsText("logout"));
        assertEquals("Reset App State", headerArea.getBurgerMenuOptionsText("resetAppState"));
    }

    @Test
    public void clickableAllItemsBurgerMenuOptionTest() throws InterruptedException {
        headerArea.clickCartIcon();

        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        headerArea.clickableBurgerMenuOptions("allItems");
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void clickableAboutBurgerMenuOptionTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        headerArea.clickableBurgerMenuOptions("about");
        assertEquals("https://saucelabs.com/", driver.getCurrentUrl());
    }

    @Test
    public void clickableLogoutBurgerMenuOptionTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        headerArea.clickableBurgerMenuOptions("logout");
        assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
    }

    public void selectsProductHelperMethod() {
        productsPage.clickAddToCartButton("addProductButtonSauceLabsBackpack");
    }

    @Test
    public void clickableResetAppStateBurgerMenuOptionTest() throws InterruptedException {
        selectsProductHelperMethod();

        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        headerArea.clickableBurgerMenuOptions("resetAppState");

        assertFalse(headerArea.isShoppingCartIconBadgeDisplayed());
    }

    @Test
    public void clickableXButtonBurgerMenuOptionTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        headerArea.clickableBurgerMenuOptions("xButton");
        Thread.sleep(600);

        assertTrue(headerArea.isBurgerMenuSuccessfullyClosed());
    }

    @Test
    public void clickableCartIconTest() {
        headerArea.clickCartIcon();

        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
    }

    @Test
    public void pageTitleUIValidationTest() {
        assertEquals("\"DM Mono\", \"sans-serif\"", headerArea.getFontAndFontSize("headerAreaTitle", "font-family"));
        assertEquals("24px", headerArea.getFontAndFontSize("headerAreaTitle", "font-size"));
    }

    @Test
    public void burgerMenuAllItemsUIValidationTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        assertEquals("#18583a", headerArea.burgerMenuOptionsColor("allItems"));
        assertEquals("\"DM Mono\", \"sans-serif\"", headerArea.getFontAndFontSize("allItems", "font-family"));
        assertEquals("16px", headerArea.getFontAndFontSize("allItems", "font-size"));

        headerArea.hoverAction("allItems");
        Thread.sleep(600);
        assertEquals("#3ddc91", headerArea.getHoverColor("allItems"));
    }

    @Test
    public void burgerMenuAboutUIValidationTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        assertEquals("\"DM Mono\", \"sans-serif\"", headerArea.getFontAndFontSize("about", "font-family"));
        assertEquals("16px", headerArea.getFontAndFontSize("about", "font-size"));
        assertEquals("#18583a", headerArea.burgerMenuOptionsColor("about"));

        headerArea.hoverAction("about");
        Thread.sleep(600);
        assertEquals("#3ddc91", headerArea.getHoverColor("about"));
    }

    @Test
    public void burgerMenuLogoutUIValidationTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        assertEquals("\"DM Mono\", \"sans-serif\"", headerArea.getFontAndFontSize("logout", "font-family"));
        assertEquals("16px", headerArea.getFontAndFontSize("logout", "font-size"));
        assertEquals("#18583a", headerArea.burgerMenuOptionsColor("logout"));

        headerArea.hoverAction("logout");
        Thread.sleep(600);
        assertEquals("#3ddc91", headerArea.getHoverColor("logout"));
    }

    @Test
    public void burgerMenuResetAppStateUIValidationTest() throws InterruptedException {
        headerArea.clickBurgerMenu();
        Thread.sleep(600);

        assertEquals("\"DM Mono\", \"sans-serif\"", headerArea.getFontAndFontSize("resetAppState", "font-family"));
        assertEquals("16px", headerArea.getFontAndFontSize("resetAppState", "font-size"));
        assertEquals("#18583a", headerArea.burgerMenuOptionsColor("resetAppState"));

        headerArea.hoverAction("resetAppState");
        Thread.sleep(600);
        assertEquals("#3ddc91", headerArea.getHoverColor("resetAppState"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
