package com.veyra.mobile.driver;

import com.veyra.mobile.config.Config;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Path;
import java.time.Duration;

/** Builds an {@link AndroidDriver} from {@link Config}. */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.deviceName())
                .setApp(Path.of(Config.appPath()).toAbsolutePath().toString())
                .setAppPackage(Config.appPackage())
                .setAppActivity(Config.appActivity())
                .setAppWaitActivity("*")
                .setAutoGrantPermissions(true)
                // Fresh app data for every session: each test starts logged out with an empty cart.
                .setNoReset(false)
                .setFullReset(false)
                .setNewCommandTimeout(Config.newCommandTimeout())
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120))
                .setAdbExecTimeout(Duration.ofSeconds(60));

        if (Config.udid() != null && !Config.udid().isBlank()) {
            options.setUdid(Config.udid());
        }
        if (Config.platformVersion() != null && !Config.platformVersion().isBlank()) {
            options.setPlatformVersion(Config.platformVersion());
        }

        try {
            return new AndroidDriver(URI.create(Config.appiumUrl()).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Bad appium.url: " + Config.appiumUrl(), e);
        }
    }
}
