package com.veyra.mobile.driver;

import io.appium.java_client.android.AndroidDriver;

/** Holds one driver per test thread so suites can run in parallel across devices. */
public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("No driver started on this thread. Did the test extend BaseTest?");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void start() {
        DRIVER.set(DriverFactory.createAndroidDriver());
    }

    public static void quit() {
        AndroidDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
