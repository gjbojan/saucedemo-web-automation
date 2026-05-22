package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By productsPageTitle = By.xpath("//span[@class='title']");
    private By productsTitle = By.className("inventory_item_name");
    private By productsDescription = By.className("inventory_item_desc");
    private By productsPrice = By.className("inventory_item_price");
    private By productsImage = By.cssSelector(".inventory_item img");
    private By addProductButton = By.className("btn");
    private By addProductButtonSauceLabsBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private By addProductButtonSauceLabsBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private By removeButtonSauceLabsBikeLight = By.id("remove-sauce-labs-bike-light");
    private By removeButtonSauceLabsBackpack = By.id("remove-sauce-labs-backpack");
    private By sauceLabsBackpackProductPicture = By.xpath("//*[@id=\"item_4_img_link\"]/img");
    private By dropDownMenu = By.className("product_sort_container");

    private By sauceLabsBackpackTitle = By.xpath("//*[@id=\"item_4_title_link\"]/div");
    private By sauceLabsBackpackDescription = By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[2]/div[1]/div");
    private By sauceLabsBackpackPrice = By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[2]/div[2]/div");

    //Actions
    public String getProductsPageTitleText() {
        return driver.findElement(productsPageTitle).getText();
    }

    public List<String> getProductContent(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "productstitle": locator = productsTitle; break;
            case "productsdescription": locator = productsDescription; break;
            case "productsprice": locator = productsPrice; break;
            case "addproductbutton": locator = addProductButton; break;
            default: throw new IllegalArgumentException("Unknown element" + elementName);
        }
        List<String> productContents = new ArrayList<>();
        List<WebElement> productContentElements = driver.findElements(locator);

        for (int i = 0; i < productContentElements.size(); i++) {
            productContents.add((productContentElements.get(i).getText()));
        }

        return productContents;
    }

    public List<String> getProductImage() {
        List<String> productImages = new ArrayList<>();
        List<WebElement> productImageElements = driver.findElements(productsImage);

        for (int i = 0; i < productImageElements.size(); i++) {
            productImages.add(productImageElements.get(i).getAttribute("src"));
        }

        return productImages;
    }

    public boolean isProductsImageDisplayed() {
        try {
            List<String> productImages = new ArrayList<>();
            List<WebElement> productImageElements = driver.findElements(productsImage);

            for (int i = 0; i < productImageElements.size(); i++) {
                productImages.add(productImageElements.get(i).getAttribute("src"));
            }
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean contentProductsPage(List<String> productContentList) {
        if (productContentList == null || productContentList.isEmpty()) {
            return false;
        }

        for(int i=0; i<productContentList.size(); i++) {
            if (productContentList.get(i) == null || productContentList.get(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void clickAddToCartButton(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "addproductbuttonsaucelabsbackpack": locator = addProductButtonSauceLabsBackpack; break;
            case "addproductbuttonsaucelabsbikelight": locator = addProductButtonSauceLabsBikeLight; break;
            default: throw new IllegalArgumentException("Unknown element" + elementName);
        }
        driver.findElement(locator).click();
    }

    public void clickRemoveButton(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "removebuttonsaucelabsbackpack": locator = removeButtonSauceLabsBackpack; break;
            case "removebuttonsaucelabsbikelight": locator = removeButtonSauceLabsBikeLight; break;
            default: throw new IllegalArgumentException("Unknown element" + elementName);
        }
        driver.findElement(locator).click();
    }

    public boolean isRemoveButtonDisplayed() {
        try {
            driver.findElement(removeButtonSauceLabsBackpack).isDisplayed();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isAddToCartButtonDisplayed() {
        try {
            driver.findElement(addProductButtonSauceLabsBackpack).isDisplayed();
            return true;
        }
        catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickProductAction(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "saucelabsbackpackproducttitle": locator = sauceLabsBackpackTitle; break;
            case "saucelabsbackpackproductpicture": locator = sauceLabsBackpackProductPicture; break;
            default: throw new IllegalArgumentException("Unknown element" + elementName);
        }
        driver.findElement(locator).click();
    }

    public void clickDropDownMenu() {
        driver.findElement(dropDownMenu).click();
    }

    public List<WebElement> getAllOptionsFromDropDownMenu() {
        Select orderingDropDown = new Select(driver.findElement(dropDownMenu));

        return orderingDropDown.getOptions();
    }

    public void selectDropDownMenuOption(int optionIndex) {
        Select orderingDropDown = new Select(driver.findElement(dropDownMenu));

        orderingDropDown.selectByIndex(optionIndex);
    }

    public String getFirstDropDownMenuOptionText() {
        Select orderingDropDown = new Select(driver.findElement(dropDownMenu));

        return orderingDropDown.getFirstSelectedOption().getText();
    }

    public boolean areAllProductsDescending() {
        List<Double> productsPriceList = new ArrayList<>();

        List<WebElement> productPriceElements = driver.findElements(productsPrice);

        for(int i=0; i<productPriceElements.size(); i++) {
            productsPriceList.add(Double.parseDouble(productPriceElements.get(i).getText().substring(1)));
        }

        for(int i=0; i< productsPriceList.size(); i++) {
            if(productsPriceList.get(i) >= productsPriceList.get(i+1)) {
                return true;
            }
        }
        return false;
    }

    public boolean areAllProductsAscending() {
        List<Double> productPriceList = new ArrayList<>();

        List<WebElement> productPriceElements = driver.findElements(productsPrice);

        for(int i=0; i<productPriceElements.size(); i++) {
            productPriceList.add(Double.parseDouble(productPriceElements.get(i).getText().substring(1)));
        }

        for(int i=0; i<productPriceList.size(); i++) {
            if(productPriceList.get(i) <= productPriceList.get(i+1)) {
                return true;
            }
        }
        return false;
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = productsPageTitle; break;
            case "saucelabsbackpacktitle": locator = sauceLabsBackpackTitle; break;
            case "saucelabsbackpackdescription": locator = sauceLabsBackpackDescription; break;
            case "saucelabsbackpackprice": locator = sauceLabsBackpackPrice; break;
            case "addproductbuttonsaucelabsbackpack": locator = addProductButtonSauceLabsBackpack; break;
            case "removebuttonsaucelabsbackpack": locator = removeButtonSauceLabsBackpack; break;
            default: throw new IllegalArgumentException("Unknown element" + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getColor(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "saucelabsbackpacktitle": locator = sauceLabsBackpackTitle; break;
            case "addproductbuttonsaucelabsbackpack": locator = addProductButtonSauceLabsBackpack; break;
            case "removebuttonsaucelabsbackpack": locator = removeButtonSauceLabsBackpack; break;
            default: throw new IllegalArgumentException("Unknown element" + elementName);
        }
        Color elementsColor = Color.fromString(driver.findElement(locator).getCssValue(propertyName));
        return elementsColor.asHex();
    }

    public void sauceLabsBackpackTitleHoverAction() {
        new Actions(driver).moveToElement(driver.findElement(sauceLabsBackpackTitle)).perform();
    }
}
