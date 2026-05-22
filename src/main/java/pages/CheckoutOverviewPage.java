package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage {

    private WebDriver driver;

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By pageTitle = By.xpath("//span[@class='title']");
    private By quantityLabel = By.className("cart_quantity_label");
    private By descriptionLabel = By.className("cart_desc_label");
    private By paymentInformationLabel = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[1]");
    private By shippingInformationLabel = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[3]");
    private By priceTotalLabel = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[5]");
    private By cancelButton = By.id("cancel");
    private By finishButton = By.id("finish");
    private By sauceLabsBackpackProductTitle = By.xpath("//*[@id=\"item_4_title_link\"]/div");
    private By sauceLabsBackpackProductDescription = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[3]/div[2]/div[1]");
    private By sauceLabsBackpackProductPrice = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[3]/div[2]/div[2]/div");
    private By sauceLabsBackpackProductQuantity = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[3]/div[1]");
    private By sauceLabsBikeLightProductTitle = By.xpath("//*[@id=\"item_0_title_link\"]/div");
    private By sauceLabsBikeLightProductDescription = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[4]/div[2]/div[1]");
    private By sauceLabsBikeLightProductPrice = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[4]/div[2]/div[2]/div");
    private By sauceLabsBikeLightProductQuantity = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[4]/div[1]");
    private By productTitles = By.className("inventory_item_name");
    private By productDescriptions = By.className("inventory_item_desc");
    private By productPrices = By.className("inventory_item_price");
    private By paymentInformation = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[2]");
    private By shippingInformation = By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[4]");
    private By itemTotal = By.cssSelector("div.summary_subtotal_label");
    private By tax = By.cssSelector("div.summary_tax_label");
    private By total = By.cssSelector("div.summary_total_label");

    //Actions
    public String getPageTitleText() {
        return driver.findElement(pageTitle).getText();
    }

    public String getPageLabels(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "quantitylabel": locator = quantityLabel; break;
            case "descriptionlabel": locator = descriptionLabel; break;
            case "paymentinformationlabel": locator = paymentInformationLabel; break;
            case "shippinginformationlabel": locator = shippingInformationLabel; break;
            case "pricetotallabel": locator = priceTotalLabel; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String getButtonText(String elementName ) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "cancelbutton": locator = cancelButton; break;
            case "finishbutton": locator = finishButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public void clickAButton(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "cancelbutton": locator = cancelButton; break;
            case "finishbutton": locator = finishButton; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        driver.findElement(locator).click();
    }

    public String getProductContentText(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "saucelabsbackpacktitle": locator = sauceLabsBackpackProductTitle; break;
            case "saucelabsbackpackdescription": locator = sauceLabsBackpackProductDescription; break;
            case "saucelabsbackpackprice": locator = sauceLabsBackpackProductPrice; break;
            case "saucelabsbackpackquantity": locator = sauceLabsBackpackProductQuantity; break;

            case "saucelabsbikelighttitle": locator = sauceLabsBikeLightProductTitle; break;
            case "saucelabsbikelightdescription": locator = sauceLabsBikeLightProductDescription; break;
            case "saucelabsbikelightprice": locator = sauceLabsBikeLightProductPrice; break;
            case "saucelabsbikelightquantity": locator = sauceLabsBikeLightProductQuantity; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public List<String> productContent(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "productstitles": locator = productTitles; break;
            case "productsdescriptions": locator = productDescriptions; break;
            case "productsprices": locator = productPrices; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        List<String> productContent = new ArrayList<>();
        List<WebElement> productContentElements = driver.findElements(locator);

        for(int i=0; i<productContentElements.size(); i++) {
            productContent.add((productContentElements.get(i).getText()));
        }
        return productContent;
    }

    public boolean productContentCheck(List<String> productContentList) {
        if(productContentList == null || productContentList.isEmpty()) {
            return false;
        }

        for(int i=0; i<productContentList.size(); i++) {
            if(productContentList.get(i) == null || productContentList.get(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void clickSauceLabsBackpackProductTitle() {
        driver.findElement(sauceLabsBackpackProductTitle).click();
    }

    public String getInformation(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "paymentinformation": locator = paymentInformation; break;
            case "shippinginformation": locator = shippingInformation; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String priceTotalCalculation(List<String> productList) {
        double productPrice;
        double sumProductsPrice = 0;
        double getTax;
        String priceTotal;

        for(int i=0; i<productList.size(); i++) {
            productPrice = Double.parseDouble(productList.get(i).substring(1));
            sumProductsPrice += productPrice;
        }
        getTax = sumProductsPrice*0.08;
        getTax = Math.round(getTax *100.0) / 100.0;

        double calculatedPrice = sumProductsPrice + getTax;

        priceTotal = String.valueOf(calculatedPrice);

        return "Total: " + "$" + priceTotal;
    }

    public String getIndividualOrderSummaryPrices(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "itemtotal": locator = itemTotal; break;
            case "tax": locator = tax; break;
            case "total": locator = total; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getText();
    }

    public String getFontAndFontSize(String elementName, String propertyName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "pagetitle": locator = pageTitle; break;
            case "quantitylabel": locator = quantityLabel; break;
            case "descriptionlabel": locator = descriptionLabel; break;
            case "cancelbutton": locator = cancelButton; break;
            case "finishbutton": locator = finishButton; break;
            case "paymentinformationlabel": locator = paymentInformationLabel; break;
            case "paymentinformation": locator = paymentInformation; break;
            case "shippinginformationlabel": locator = shippingInformationLabel; break;
            case "shippinginformation": locator = shippingInformation; break;
            case "pricetotallabel": locator = priceTotalLabel; break;
            case "itemtotal": locator = itemTotal; break;
            case "tax": locator = tax; break;
            case "total": locator = total; break;
            case "productstitles": locator = productTitles; break;
            case "productsdescriptions": locator = productDescriptions; break;
            case "productsprices": locator = productPrices; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        return driver.findElement(locator).getCssValue(propertyName);
    }

    public String getColor(String elementName, String propertyName) {
        By locator;
        switch (elementName.toLowerCase()) {
            case "finishbutton": locator = finishButton; break;
            case "saucelabsbackpacktitle": locator = sauceLabsBackpackProductTitle; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        Color colorElement = Color.fromString(driver.findElement(locator).getCssValue(propertyName));
        return colorElement.asHex();
    }

    public void hoverBackpackTitleAction() {
        new Actions(driver).moveToElement(driver.findElement(sauceLabsBackpackProductTitle)).perform();
    }
}
