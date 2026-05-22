package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.Color;

public class CheckoutCompletePage {

    private WebDriver driver;

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By pageTitle = By.xpath("//span[@class='title']");
    private By thankYouMessage = By.className("complete-header");
    private By orderDispatchMessage = By.className("complete-text");
    private By backHomeButton = By.id("back-to-products");
    private By successfulPicture = By.className("pony_express");

    //Actions
    public String getPageTitleText() {
        return driver.findElement(pageTitle).getText();
    }

    public String getMessages(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "thankyoumessage": locator = thankYouMessage; break;
            case "orderdispatchmessage": locator = orderDispatchMessage; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String getSuccessfulPictureURL() {
        return driver.findElement(successfulPicture).getAttribute("src");
    }

    public void clickBackHomeButton() {
        driver.findElement(backHomeButton).click();
    }

    public String getBackHomeButtonText() {
        return driver.findElement(backHomeButton).getText();
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = pageTitle; break;
            case "thankyoumessage": locator = thankYouMessage; break;
            case "orderdispatchmessage": locator = orderDispatchMessage; break;
            case "backhomebutton": locator = backHomeButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getBackHomeButtonColor(String propertyName) {
        Color colorElement = Color.fromString(driver.findElement(backHomeButton).getCssValue(propertyName));
        return colorElement.asHex();
    }

    public boolean isSuccessfulPictureDisplayed() {
        try {
            driver.findElement(successfulPicture).isDisplayed();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }
}
