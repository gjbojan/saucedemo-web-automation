package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By cartPageTitle = By.xpath("//span[@class='title']");
    private By quantityText = By.className("cart_quantity_label");
    private By descriptionText = By.className("cart_desc_label");
    private By quantityNumber = By.className("cart_quantity");
    private By productTitle = By.className("inventory_item_name");
    private By productDescription = By.className("inventory_item_desc");
    private By productPrice = By.className("inventory_item_price");
    private By removeButton = By.id("remove-sauce-labs-backpack");
    private By continueShoppingButton = By.id("continue-shopping");
    private By checkoutButton = By.id("checkout");

    //Actions
    public String getCartPageContent(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = cartPageTitle; break;
            case "quantitytext": locator = quantityText; break;
            case "descriptiontext": locator = descriptionText; break;
            case "continueshoppingbutton": locator = continueShoppingButton; break;
            case "checkoutbutton": locator = checkoutButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String getProductContent(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "quantitynumber": locator = quantityNumber; break;
            case "producttitle": locator = productTitle; break;
            case "productdescription": locator = productDescription; break;
            case "productprice": locator = productPrice; break;
            case "removebutton": locator = removeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public void clickAButton(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "checkoutbutton": locator = checkoutButton; break;
            case "continueshoppingbutton": locator = continueShoppingButton; break;
            case "removebutton": locator = removeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        driver.findElement(locator).click();
    }

    public boolean isProductInCartPage() {
        try {
            driver.findElement(productTitle).getText();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickProductTitle() {
        driver.findElement(productTitle).click();
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = cartPageTitle; break;
            case "quantitytext": locator = quantityText; break;
            case "descriptiontext": locator = descriptionText; break;
            case "continueshoppingbutton": locator = continueShoppingButton; break;
            case "checkoutbutton": locator = checkoutButton; break;
            case "quantitynumber": locator = quantityNumber; break;
            case "producttitle": locator = productTitle; break;
            case "productdescription": locator = productDescription; break;
            case "productprice": locator = productPrice; break;
            case "removebutton": locator = removeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getColor(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "checkoutbutton": locator = checkoutButton; break;
            case "producttitle": locator = productTitle; break;
            case "removebutton": locator = removeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color colorElement = Color.fromString(driver.findElement(locator).getCssValue(propertyName));
        return colorElement.asHex();
    }

    public void hoverOverProductTitleAction() {
        new Actions(driver).moveToElement(driver.findElement(productTitle)).perform();
    }
}
