package com.cura.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * The hamburger menu (#menu-toggle) that slides #sidebar-wrapper in from the right with
 * Home, Login or History/Profile/Logout. The slide is a CSS transition, so after the toggle we wait
 * until the panel has fully entered the viewport before reading or clicking its links.
 */
public class SideMenu extends BasePage {

    private static final By TOGGLE = By.id("menu-toggle");
    private static final By WRAPPER = By.id("sidebar-wrapper");
    private static final By LINKS = By.cssSelector("#sidebar-wrapper a:not(#menu-close)");
    private static final By MENU_ITEMS = By.cssSelector("#sidebar-wrapper li:not(.sidebar-brand) a");

    public SideMenu(WebDriver driver) {
        super(driver);
    }

    /**
     * Opens the menu. Right after a page load the toggle's jQuery handler may not be bound yet, so a
     * click that does not slide the panel in is retried a few times before giving up.
     */
    public SideMenu open() {
        TimeoutException last = null;
        for (int attempt = 0; attempt < 3; attempt++) {
            jsClick(TOGGLE);
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
                shortWait.until(d -> d.findElement(WRAPPER).getAttribute("class").contains("active"));
                shortWait.until(d -> (Boolean) ((JavascriptExecutor) d).executeScript(
                        "const r = arguments[0].getBoundingClientRect(); return r.width > 0 && r.left < window.innerWidth - 10;",
                        d.findElement(WRAPPER)));
                return this;
            } catch (TimeoutException e) {
                last = e;
                log.warn("Side menu did not open on attempt {}; retrying", attempt + 1);
            }
        }
        throw last;
    }

    public List<String> links() {
        return driver.findElements(LINKS).stream()
                .map(e -> e.getDomProperty("textContent").trim())
                .filter(t -> !t.isEmpty())
                .toList();
    }

    /** Clicks a menu link and waits for the navigation it triggers (Home reloads the same URL, so URL checks would not do). */
    public void choose(String linkText) {
        WebElement link = driver.findElement(By.xpath("//nav[@id='sidebar-wrapper']//a[normalize-space()='" + linkText + "']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.stalenessOf(link));
    }

    /** The menu entries below the brand link, in order: Home, Login or Home, History, Profile, Logout. */
    public List<String> menuItems() {
        return driver.findElements(MENU_ITEMS).stream()
                .map(e -> e.getDomProperty("textContent").trim())
                .filter(t -> !t.isEmpty())
                .toList();
    }
}
