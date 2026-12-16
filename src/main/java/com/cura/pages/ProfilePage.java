package com.cura.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Profile page (profile.php#profile); the demo only shows an "Under construction." notice and a Logout button. */
public class ProfilePage extends BasePage {

    private static final By TITLE = By.cssSelector("#profile h2");
    private static final By NOTICE = By.cssSelector("#profile p.lead");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public ProfilePage waitForLoad() {
        waitForVisible(TITLE);
        return this;
    }

    public boolean isDisplayed() {
        return !driver.findElements(TITLE).isEmpty() && "Profile".equals(text(TITLE));
    }

    /** The first lead paragraph, "Under construction." on the demo. */
    public String notice() {
        return text(NOTICE);
    }
}
