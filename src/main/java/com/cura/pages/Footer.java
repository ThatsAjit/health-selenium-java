package com.cura.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The page footer: clinic name, postal address, phone and e-mail link, present on every page. */
public class Footer extends BasePage {

    private static final By NAME = By.cssSelector("footer h4");
    private static final By ADDRESS = By.cssSelector("footer p");
    private static final By PHONE = By.cssSelector("footer ul.list-unstyled li");
    private static final By EMAIL = By.cssSelector("footer a[href^='mailto:']");

    public Footer(WebDriver driver) {
        super(driver);
    }

    public String name() {
        return text(NAME);
    }

    /** The address with its line break collapsed to a single space. */
    public String address() {
        return text(ADDRESS).replaceAll("\\s+", " ");
    }

    public String phone() {
        return text(PHONE);
    }

    public String email() {
        return text(EMAIL);
    }

    public String emailLink() {
        return waitForVisible(EMAIL).getDomAttribute("href");
    }
}
