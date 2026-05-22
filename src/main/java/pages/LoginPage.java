package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.Color;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    private By errorBlock = By.className("error-message-container");
    private By errorBlockText = By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3");
    private By xButton = By.className("error-button");
    private By loginTitle = By.className("login_logo");


    //Actions
    public void login(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorBlock).getText();
    }

    public void closeErrorMessage() {
        driver.findElement(xButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            driver.findElement(errorBlockText).isDisplayed();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public String urlValidation() {
        return driver.getCurrentUrl();
    }

    public String fontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = loginTitle; break;
            case "usernamefield": locator = usernameField; break;
            case "passwordfield": locator = passwordField; break;
            case "loginbutton": locator = loginButton; break;
            case "errorblocktext": locator = errorBlockText; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getLoginPageTitle() {
        return driver.findElement(loginTitle).getText();
    }

    public String getLoginButtonText() {
        return driver.findElement(loginButton).getAttribute("value");
    }

    public String getElementColor(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "loginbutton": locator = loginButton; break;
            case "errorblock": locator = errorBlock; break;
            case "errorblocktext": locator = errorBlockText; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color elementColor = Color.fromString(driver.findElement(locator).getCssValue(propertyName));
        return elementColor.asHex();
    }

    public String getLoginFieldsText(String elementName) {
        By locator;

        switch(elementName.toLowerCase()) {
            case "usernamefield": locator = usernameField; break;
            case "passwordfield": locator = passwordField; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getAttribute("placeholder");
    }
}
