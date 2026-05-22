package saucedemotests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.CheckoutYourInformationPage;
import pages.HeaderArea;
import pages.LoginPage;
import utils.DisableChangePasswordPopup;

import static org.junit.Assert.*;

public class CheckoutYourInformationPageTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private CheckoutYourInformationPage checkoutYourInformationPage;
    private HeaderArea headerArea;
    private CartPage cartPage;

    @BeforeEach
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
    }


    @Test
    public void checkoutInformationPageTitleValidationTest() {
        assertEquals("Checkout: Your Information", checkoutYourInformationPage.checkoutInformationPageContent("pageTitle"));
    }

    @Test
    public void checkoutInformationPageFieldsContentValidationTest() {
        assertEquals("First Name", checkoutYourInformationPage.getFieldsText("firstNameField"));
        assertEquals("Last Name", checkoutYourInformationPage.getFieldsText("lastNameField"));
        assertEquals("Zip/Postal Code", checkoutYourInformationPage.getFieldsText("postalCodeField"));
    }

    @Test
    public void checkoutInformationPageButtonsContentValidationTest() {
        assertEquals("Cancel", checkoutYourInformationPage.checkoutInformationPageContent("cancelButton"));
        assertEquals("Continue", checkoutYourInformationPage.getContinueButtonText());
    }

    @org.junit.jupiter.api.Test
    public void clickableCancelButtonTest() {
        checkoutYourInformationPage.clickAButton("cancelButton");

        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
    }

    @ParameterizedTest
    @CsvSource({
            ",,",
            ",,1000",
            ",Stankovic,1000"
    })
    public void invalidUsageOfContinueButtonFirstNameIsRequiredTest(String nameValue, String lastNameValue, String postalCodeValue) {
        checkoutYourInformationPage.enterInformationAndClickContinue(nameValue, lastNameValue, postalCodeValue);

        assertEquals("Error: First Name is required", checkoutYourInformationPage.getTextFromErrorBlock());
        assertTrue(checkoutYourInformationPage.isErrorMessageDisplayed());
    }

    @ParameterizedTest
    @CsvSource({
            "Marko,,",
            "Marko,,1000"
    })
    public void invalidUsageOfContinueButtonLastNameIsRequiredTest(String nameValue, String lastNameValue, String postalCodeValue) {
        checkoutYourInformationPage.enterInformationAndClickContinue(nameValue, lastNameValue, postalCodeValue);

        assertEquals("Error: Last Name is required", checkoutYourInformationPage.getTextFromErrorBlock());
        assertTrue(checkoutYourInformationPage.isErrorMessageDisplayed());
    }

    @Test
    public void invalidUsageOfContinueButtonPostalCodeIsRequiredTest() {
        checkoutYourInformationPage.enterInformationAndClickContinue("Marko", "Stankovic", "");

        assertEquals("Error: Postal Code is required", checkoutYourInformationPage.getTextFromErrorBlock());
        assertTrue(checkoutYourInformationPage.isErrorMessageDisplayed());
    }

    @Test
    public void successfulUsageOfContinueButton() {
        checkoutYourInformationPage.enterInformationAndClickContinue("Marko", "Stankovic", "1000");

        assertEquals("https://www.saucedemo.com/checkout-step-two.html", driver.getCurrentUrl());
    }

    @Test
    public void closeErrorMessageTest() {
        checkoutYourInformationPage.clickAButton("continueButton");

        checkoutYourInformationPage.clickAButton("xButton");

        assertFalse(checkoutYourInformationPage.isErrorMessageDisplayed());
    }

    @Test
    public void checkoutInformationPageTitleUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", checkoutYourInformationPage.getFontAndFontSize("pageTitle", "font-family"));
        assertEquals("18px", checkoutYourInformationPage.getFontAndFontSize("pageTitle", "font-size"));
    }

    @Test
    public void checkoutInformationPageFieldsUIValidationTest() {
        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutYourInformationPage.getFontAndFontSize("firstNameField", "font-family"));
        assertEquals("14px", checkoutYourInformationPage.getFontAndFontSize("firstNameField", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutYourInformationPage.getFontAndFontSize("lastNameField", "font-family"));
        assertEquals("14px", checkoutYourInformationPage.getFontAndFontSize("lastNameField", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutYourInformationPage.getFontAndFontSize("postalCodeField", "font-family"));
        assertEquals("14px", checkoutYourInformationPage.getFontAndFontSize("postalCodeField", "font-size"));
    }

    @Test
    public void checkoutInformationPageButtonsUIValidationTest() {
        assertEquals("\"DM Sans\", sans-serif", checkoutYourInformationPage.getFontAndFontSize("cancelButton", "font-family"));
        assertEquals("16px", checkoutYourInformationPage.getFontAndFontSize("cancelButton", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", checkoutYourInformationPage.getFontAndFontSize("continueButton", "font-family"));
        assertEquals("16px", checkoutYourInformationPage.getFontAndFontSize("continueButton", "font-size"));

        assertEquals("#132322", checkoutYourInformationPage.getColor("continueButton", "color"));
        assertEquals("#3ddc91", checkoutYourInformationPage.getColor("continueButton", "background-color"));
    }

    @Test
    public void checkoutInformationPageErrorBlockUIValidationTest() {
        checkoutYourInformationPage.clickAButton("continueButton");

        assertEquals("Roboto, Arial, Helvetica, sans-serif", checkoutYourInformationPage.getFontAndFontSize("errorBlockText", "font-family"));
        assertEquals("14px", checkoutYourInformationPage.getFontAndFontSize("errorBlockText", "font-size"));
        assertEquals("#ffffff", checkoutYourInformationPage.getColor("errorBlockText", "color"));
        assertEquals("#e2231a", checkoutYourInformationPage.getColor("errorBlock", "background-color"));
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
