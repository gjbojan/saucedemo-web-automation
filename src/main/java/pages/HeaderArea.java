package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;

public class HeaderArea {

    private WebDriver driver;

    public HeaderArea(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By headerAreaTitle = By.className("app_logo");
    private By burgerMenuAllItems = By.id("inventory_sidebar_link");
    private By burgerMenuAbout = By.id("about_sidebar_link");
    private By burgerMenuLogout = By.id("logout_sidebar_link");
    private By burgerMenuResetAppState = By.id("reset_sidebar_link");
    private By burgerMenu = By.id("react-burger-menu-btn");
    private By burgerMenuXButton = By.id("react-burger-cross-btn");
    private By cartIcon = By.className("shopping_cart_link");
    private By shoppingCartIconBadge = By.className("shopping_cart_badge");

    //Actions
    public String getHeaderAreaTitleText() {
        return driver.findElement(headerAreaTitle).getText();
    }

    public void clickBurgerMenu() {
        driver.findElement(burgerMenu).click();
    }

    public String getBurgerMenuOptionsText(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "allitems": locator = burgerMenuAllItems; break;
            case "about": locator = burgerMenuAbout; break;
            case "logout": locator = burgerMenuLogout; break;
            case "resetappstate": locator = burgerMenuResetAppState; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public void clickableBurgerMenuOptions(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "allitems": locator = burgerMenuAllItems; break;
            case "about": locator = burgerMenuAbout; break;
            case "logout": locator = burgerMenuLogout; break;
            case "resetappstate": locator = burgerMenuResetAppState; break;
            case "xbutton": locator = burgerMenuXButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        driver.findElement(locator).click();
    }

    public void hoverAction(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "allitems": locator = burgerMenuAllItems; break;
            case "about": locator = burgerMenuAbout; break;
            case "logout": locator = burgerMenuLogout; break;
            case "resetappstate": locator = burgerMenuResetAppState; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        new Actions(driver).moveToElement(driver.findElement(locator)).perform();
    }

    public String getHoverColor(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "allitems": locator = burgerMenuAllItems; break;
            case "about": locator = burgerMenuAbout; break;
            case "logout": locator = burgerMenuLogout; break;
            case "resetappstate": locator = burgerMenuResetAppState; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color hoverColor = Color.fromString(driver.findElement(locator).getCssValue("color"));
        return hoverColor.asHex();
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "headerareatitle": locator = headerAreaTitle; break;
            case "allitems": locator = burgerMenuAllItems; break;
            case "about": locator = burgerMenuAbout; break;
            case "logout": locator = burgerMenuLogout; break;
            case "resetappstate": locator = burgerMenuResetAppState; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String burgerMenuOptionsColor(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "allitems": locator = burgerMenuAllItems; break;
            case "about": locator = burgerMenuAbout; break;
            case "logout": locator = burgerMenuLogout; break;
            case "resetappstate": locator = burgerMenuResetAppState; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color colorBeforeHover = Color.fromString(driver.findElement(locator).getCssValue("color"));
        return colorBeforeHover.asHex();
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    public boolean isShoppingCartIconBadgeDisplayed() {
        try {
            driver.findElement(shoppingCartIconBadge).getText();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public int getShoppingCartIconBadgeNumber() {
        return Integer.parseInt(driver.findElement(shoppingCartIconBadge).getText());
    }

    public boolean isBurgerMenuSuccessfullyClosed() {
        try {
            return !driver.findElement(burgerMenuXButton).isDisplayed();
        }
        catch (NoSuchElementException e) {
            return true;
        }
    }
}
