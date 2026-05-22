package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.Color;

import java.util.ArrayList;

public class FooterArea {

    private WebDriver driver;

    public FooterArea(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By footerPrivacyPolicyText = By.className("footer_copy");
    private By twitterIcon = By.className("social_twitter");
    private By facebookIcon = By.className("social_facebook");
    private By linkedinIcon = By.className("social_linkedin");

    //Actions
    public String getFooterPrivacyPolicyText() {
        return driver.findElement(footerPrivacyPolicyText).getText();
    }

    public void clickSocialMediaIcons(String elementName) {
        By locator;

        switch (elementName.toLowerCase()) {
            case "twittericon": locator = twitterIcon; break;
            case "facebookicon": locator = facebookIcon; break;
            case "linkedinicon": locator = linkedinIcon; break;
            default: throw new IllegalArgumentException("Unknown element: " + elementName);
        }
        driver.findElement(locator).click();
    }

    public void switchToNewTab() {
        String tab;
        String mainTab = driver.getWindowHandle();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        for(int i=0; i<tabs.size(); i++) {
            tab = tabs.get(i);
            if(!tab.equals(mainTab)) {
                driver.switchTo().window(tab);
            }
        }
    }

    public String getPrivacyPolicyTextFontAndFontSize(String propertyName) {
        return driver.findElement(footerPrivacyPolicyText).getCssValue(propertyName);
    }

    public String getPrivacyPolicyTextColor() {
        Color privacyPolicyTextColor = Color.fromString(driver.findElement(footerPrivacyPolicyText).getCssValue("color"));
        return privacyPolicyTextColor.asHex();
    }
}

