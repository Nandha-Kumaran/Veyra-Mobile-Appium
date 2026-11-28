package com.veyra.mobile.pages;

import com.veyra.mobile.config.Config;
import com.veyra.mobile.driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Shared behaviour for every screen: explicit waits, taps, typing and scrolling.
 * Page objects expose user intent (login, addToCart) and keep locators private.
 */
public abstract class BasePage {

    protected static final String PKG = Config.appPackage();

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Config.explicitWait());
    }

    protected static By id(String resourceId) {
        return AppiumBy.id(PKG + ":id/" + resourceId);
    }

    protected static By accessibilityId(String description) {
        return AppiumBy.accessibilityId(description);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> allVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected void tap(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement field = visible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText();
    }

    protected boolean isShown(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isShown(By locator) {
        return isShown(locator, Duration.ofSeconds(3));
    }

    /** Scrolls the first scrollable container until the element with this resource id is on screen. */
    protected WebElement scrollToId(String resourceId) {
        // Already on screen: no scroll needed. This also covers screens with no scrollable
        // container, where UiScrollable would throw NoSuchElement.
        List<WebElement> onScreen = driver.findElements(id(resourceId));
        if (!onScreen.isEmpty() && onScreen.get(0).isDisplayed()) {
            return onScreen.get(0);
        }
        return driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                + ".scrollIntoView(new UiSelector().resourceId(\"" + PKG + ":id/" + resourceId + "\"))"));
    }

    /** Scrolls the given container until an element with this exact text is on screen. */
    protected void scrollToText(String containerResourceId, String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().resourceId(\"" + PKG + ":id/" + containerResourceId + "\"))"
                        + ".scrollIntoView(new UiSelector().text(\"" + text.replace("\"", "\\\"") + "\"))"));
    }

    protected void hideKeyboard() {
        if (driver.isKeyboardShown()) {
            driver.hideKeyboard();
        }
    }
}
