package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DisableChangePasswordPopup;

import static org.junit.Assert.*;

public class CheckoutCompletePageTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private HeaderArea headerArea;
    private CartPage cartPage;
    private CheckoutYourInformationPage checkoutYourInformationPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;

    @Before
    public void setUp() {
        driver = DisableChangePasswordPopup.getChromeSession();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        headerArea = new HeaderArea(driver);
        headerArea.clickCartIcon();

        cartPage = new CartPage(driver);
        cartPage.clickAButton("checkoutButton");

        checkoutYourInformationPage = new CheckoutYourInformationPage(driver);
        checkoutYourInformationPage.enterInformationAndClickContinue("Marko", "Stankovic", "1000");

        checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickAButton("finishButton");

        checkoutCompletePage = new CheckoutCompletePage(driver);
    }

    @Test
    public void pageTitleValidationTest() {
        assertEquals("Checkout: Complete!", checkoutCompletePage.getPageTitleText());
    }

    @Test
    public void checkoutCompletePageContentValidationTest() {
        String orderDispatchedMessage = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";

        assertEquals("Thank you for your order!", checkoutCompletePage.getMessages("thankYouMessage"));
        assertEquals(orderDispatchedMessage, checkoutCompletePage.getMessages("orderDispatchMessage"));

        assertFalse(checkoutCompletePage.getSuccessfulPictureURL().isEmpty());
        assertTrue(checkoutCompletePage.isSuccessfulPictureDisplayed());

        assertEquals("Back Home", checkoutCompletePage.getBackHomeButtonText());
    }

    @Test
    public void clickableBackHomeButtonTest() {
        checkoutCompletePage.clickBackHomeButton();

        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void pageTitleUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", checkoutCompletePage.getFontAndFontSize("pageTitle", "font-family"));
        assertEquals("18px", checkoutCompletePage.getFontAndFontSize("pageTitle", "font-size"));
    }

    @Test
    public void messagesUIValidationTest() {
        assertEquals("\"DM Mono\", sans-serif", checkoutCompletePage.getFontAndFontSize("thankYouMessage", "font-family"));
        assertEquals("24px", checkoutCompletePage.getFontAndFontSize("thankYouMessage", "font-size"));

        assertEquals("\"DM Sans\", sans-serif", checkoutCompletePage.getFontAndFontSize("orderDispatchMessage", "font-family"));
        assertEquals("14px", checkoutCompletePage.getFontAndFontSize("orderDispatchMessage", "font-size"));
    }

    @Test
    public void buttonUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", checkoutCompletePage.getFontAndFontSize("backHomeButton", "font-family"));
        assertEquals("16px", checkoutCompletePage.getFontAndFontSize("backHomeButton", "font-size"));
        assertEquals("#132322", checkoutCompletePage.getBackHomeButtonColor("color"));
        assertEquals("#3ddc91", checkoutCompletePage.getBackHomeButtonColor("background-color"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
