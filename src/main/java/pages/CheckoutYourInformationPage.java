package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.Color;

public class CheckoutYourInformationPage {

    private WebDriver driver;

    public CheckoutYourInformationPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By pageTitle = By.xpath("//span[@class='title']");
    private By cancelButton = By.id("cancel");
    private By continueButton = By.cssSelector("#continue");
    private By firstNameField = By.cssSelector("#first-name");
    private By lastNameField = By.cssSelector("#last-name");
    private By postalCodeField = By.cssSelector("#postal-code");
    private By errorBlock = By.className("error-message-container");
    private By errorBlockText = By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[1]/div[4]/h3");
    private By xButton = By.className("fa-times");

    //Actions
    public String checkoutInformationPageContent(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = pageTitle; break;
            case "cancelbutton": locator = cancelButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String getContinueButtonText() {
        return driver.findElement(continueButton).getAttribute("value");
    }

    public String getFieldsText(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "firstnamefield": locator = firstNameField; break;
            case "lastnamefield": locator = lastNameField; break;
            case "postalcodefield": locator = postalCodeField; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getAttribute("placeholder");
    }

    public void clickAButton(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "cancelbutton": locator = cancelButton; break;
            case "continuebutton": locator = continueButton; break;
            case "xbutton": locator = xButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        driver.findElement(locator).click();
    }

    public void enterInformationAndClickContinue(String firstName, String lastName, String postalCode) {
        if (firstName != null && !firstName.isEmpty())
            driver.findElement(firstNameField).sendKeys(firstName);

        if (lastName != null && !lastName.isEmpty())
            driver.findElement(lastNameField).sendKeys(lastName);

        if (postalCode != null && !postalCode.isEmpty())
            driver.findElement(postalCodeField).sendKeys(postalCode);

        driver.findElement(continueButton).click();
    }

    public String getTextFromErrorBlock() {
        return driver.findElement(errorBlock).getText();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            driver.findElement(errorBlockText).isDisplayed();
            return true;
        }
        catch(NoSuchElementException e) {
            return false;
        }
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = pageTitle; break;
            case "firstnamefield": locator = firstNameField; break;
            case "lastnamefield": locator = lastNameField; break;
            case "postalcodefield": locator = postalCodeField; break;
            case "cancelbutton": locator = cancelButton; break;
            case "continuebutton": locator = continueButton; break;
            case "errorblocktext": locator = errorBlockText; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getColor(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "continuebutton": locator = continueButton; break;
            case "errorblocktext": locator = errorBlockText; break;
            case "errorblock": locator = errorBlock; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color colorElement = Color.fromString(driver.findElement(locator).getCssValue(propertyName));
        return colorElement.asHex();
    }
}
