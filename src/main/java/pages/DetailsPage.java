package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;

public class DetailsPage {

    private WebDriver driver;

    public DetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By backToProductsButton = By.id("back-to-products");
    private By productTitle = By.className("inventory_details_name");
    private By productDescription = By.className("inventory_details_desc");
    private By productPrice = By.className("inventory_details_price");
    private By productImage = By.className("inventory_details_img");
    private By addToCartButton = By.id("add-to-cart");
    private By removeButton = By.id("remove");

    //Actions
    public void clickBackToProductsButton() {
        driver.findElement(backToProductsButton).click();
    }

    public String getProductsContent(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "backtoproductsbutton": locator = backToProductsButton; break;
            case "producttitle": locator = productTitle; break;
            case "productdescription": locator = productDescription; break;
            case "productprice": locator = productPrice; break;
            case "addtocartbutton": locator = addToCartButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String getProductsImage() {
        return driver.findElement(productImage).getAttribute("src");
    }

    public void clickAddToCartButton() {
        driver.findElement(addToCartButton).click();
    }

    public void clickRemoveButton() {
        driver.findElement(removeButton).click();
    }

    public boolean isRemoveButtonDisplayed() {
        try {
            driver.findElement(removeButton).isDisplayed();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isAddToCartButtonDisplayed() {
        try {
            driver.findElement(addToCartButton).isDisplayed();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "backtoproductsbutton": locator = backToProductsButton; break;
            case "producttitle": locator = productTitle; break;
            case "productdescription": locator = productDescription; break;
            case "productprice": locator = productPrice; break;
            case "addtocartbutton": locator = addToCartButton; break;
            case "removebutton": locator = removeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getColor(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "backtoproductsbutton": locator = backToProductsButton; break;
            case "addtocartbutton": locator = addToCartButton; break;
            case "removebutton": locator = removeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color colorElement = Color.fromString(driver.findElement(locator).getCssValue(propertyName));
        return colorElement.asHex();
    }

    public void hoverBackToProductsButtonAction() {
        new Actions(driver).moveToElement(driver.findElement(backToProductsButton)).perform();
    }
}
