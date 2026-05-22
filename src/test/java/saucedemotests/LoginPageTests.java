package saucedemotests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

import static org.junit.Assert.*;

public class LoginPageTests {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    @Test
    public void loginPageTitleTest() {
        assertEquals("Swag Labs", loginPage.getLoginPageTitle());
    }

    @Test
    public void loginContentValidationTest() {
        assertEquals("Username", loginPage.getLoginFieldsText("usernameField"));
        assertEquals("Password", loginPage.getLoginFieldsText("passwordField"));
        assertEquals("Login", loginPage.getLoginButtonText());
    }

    @Test
    public void successfulLoginTest() {
        loginPage.login("standard_user", "secret_sauce");
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }

    @Test
    public void invalidLoginBothFieldsEmptyTest() {
        loginPage.login("", "");

        assertEquals("Epic sadface: Username is required", loginPage.getErrorMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"standard_user", "korisnik"})
    public void invalidLoginPasswordFieldEmptyTest(String value) {
        loginPage.login(value, "");

        assertEquals("Epic sadface: Password is required", loginPage.getErrorMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"secret_sauce", "korisnik123"})
    public void invalidLoginUsernameFieldEmptyTest(String value) {
        loginPage.login("", value);

        assertEquals("Epic sadface: Username is required", loginPage.getErrorMessage());
    }

    @Test
    public void invalidLoginWithWrongUsernameTest() {
        loginPage.login("korisnik", "secret_sauce");

        assertEquals("Epic sadface: Username and password do not match any user in this service", loginPage.getErrorMessage());
    }

    @Test
    public void invalidLoginWithWrongPasswordTest() {
        loginPage.login("standard_user", "korisnik123");

        assertEquals("Epic sadface: Username and password do not match any user in this service", loginPage.getErrorMessage());
    }

    @Test
    public void closeErrorMessageTest() {
        loginPage.login("", "");
        loginPage.closeErrorMessage();

        assertFalse(loginPage.isErrorMessageDisplayed());
    }

    @Test
    public void urlCheckTest() {
        assertEquals("https://www.saucedemo.com/", loginPage.urlValidation());
    }

    @Test
    public void loginPageTitleTestUIValidationTest() {
        assertEquals("\"DM Mono\", \"sans-serif\"", loginPage.fontAndFontSize("pageTitle", "font-family"));
        assertEquals("24px", loginPage.fontAndFontSize("pageTitle", "font-size"));
    }
    @Test
    public void loginFormUIValidationTest() {
        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", loginPage.fontAndFontSize("usernameField", "font-family"));
        assertEquals("14px", loginPage.fontAndFontSize("usernameField", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", loginPage.fontAndFontSize("passwordField", "font-family"));
        assertEquals("14px", loginPage.fontAndFontSize("passwordField", "font-size"));

        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", loginPage.fontAndFontSize("loginButton", "font-family"));
        assertEquals("16px", loginPage.fontAndFontSize("loginButton", "font-size"));
        assertEquals("#3ddc91", loginPage.getElementColor("loginButton", "background-color"));
    }

    @Test
    public void loginErrorBlockUIValidationTests() {
        loginPage.login("", "");
        assertTrue(loginPage.isErrorMessageDisplayed());

        assertEquals("Roboto, Arial, Helvetica, sans-serif", loginPage.fontAndFontSize("errorBlockText","font-family"));
        assertEquals("14px", loginPage.fontAndFontSize("errorBlockText", "font-size"));
        assertEquals("#ffffff", loginPage.getElementColor("errorBlockText", "color"));
        assertEquals("#e2231a", loginPage.getElementColor("errorBlock", "background-color"));
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
