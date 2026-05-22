package saucedemotests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.FooterArea;
import pages.LoginPage;

import static org.junit.Assert.assertEquals;

public class FooterAreaTests {

    private WebDriver driver;
    private FooterArea footerArea;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        footerArea = new FooterArea(driver);
    }

    @Test
    public void footerPrivacyPolicyTextTest() {
        assertEquals("© 2026 Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy", footerArea.getFooterPrivacyPolicyText());
    }

    @Test
    public void correctSwitchToTwitterTest() {
        footerArea.clickSocialMediaIcons("twitterIcon");
        footerArea.switchToNewTab();

        assertEquals("https://x.com/saucelabs", driver.getCurrentUrl());
    }

    @Test
    public void correctSwitchToFacebookTest() {
        footerArea.clickSocialMediaIcons("facebookIcon");
        footerArea.switchToNewTab();

        assertEquals("https://www.facebook.com/saucelabs", driver.getCurrentUrl());
    }

    @Test
    public void correctSwitchToLinkedinTest() {
        footerArea.clickSocialMediaIcons("linkedinIcon");
        footerArea.switchToNewTab();

        assertEquals("https://www.linkedin.com/company/sauce-labs/", driver.getCurrentUrl());
    }

    @Test
    public void footerAreaUIValidationTest() {
        assertEquals("\"DM Sans\", Arial, Helvetica, sans-serif", footerArea.getPrivacyPolicyTextFontAndFontSize("font-family"));
        assertEquals("14px", footerArea.getPrivacyPolicyTextFontAndFontSize("font-size"));
        assertEquals("#ffffff", footerArea.getPrivacyPolicyTextColor());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
