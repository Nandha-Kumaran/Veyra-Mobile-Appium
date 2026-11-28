package com.veyra.mobile.base;

import com.veyra.mobile.driver.DriverManager;
import com.veyra.mobile.listeners.AllureFailureListener;
import com.veyra.mobile.pages.CatalogPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/**
 * One Appium session per test. The app's data is cleared at session start,
 * so every test begins on the catalog, logged out, with an empty cart.
 */
@Listeners(AllureFailureListener.class)
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void startSession() {
        DriverManager.start();
    }

    @AfterMethod(alwaysRun = true)
    public void endSession() {
        DriverManager.quit();
    }

    protected CatalogPage launchApp() {
        return new CatalogPage().waitUntilLoaded();
    }
}
