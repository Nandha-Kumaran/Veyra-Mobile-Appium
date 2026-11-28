package com.veyra.mobile.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

/**
 * Loads run settings from {@code config/<env>.properties} on the classpath.
 * Any key can be overridden by a JVM system property (-Dkey=value) or by an
 * environment variable with the key upper-cased and dots replaced by underscores
 * (for example {@code appium.url} becomes {@code APPIUM_URL}).
 */
public final class Config {

    private static final Properties PROPS = load();

    private Config() {
    }

    private static Properties load() {
        String env = System.getProperty("env", "local");
        String resource = "config/" + env + ".properties";
        Properties props = new Properties();
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Missing config file on classpath: " + resource);
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + resource, e);
        }
        return props;
    }

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) {
            return sys;
        }
        String envVar = System.getenv(key.toUpperCase().replace('.', '_'));
        if (envVar != null && !envVar.isBlank()) {
            return envVar;
        }
        return PROPS.getProperty(key);
    }

    public static String get(String key, String fallback) {
        String value = get(key);
        return value == null || value.isBlank() ? fallback : value;
    }

    public static Duration seconds(String key, long fallback) {
        return Duration.ofSeconds(Long.parseLong(get(key, String.valueOf(fallback))));
    }

    public static String appiumUrl()      { return get("appium.url", "http://127.0.0.1:4723"); }
    public static String appPath()        { return get("app.path", "apps/my-demo-app.apk"); }
    public static String appPackage()     { return get("app.package", "com.saucelabs.mydemoapp.android"); }
    public static String appActivity()    { return get("app.activity", ".view.activities.SplashActivity"); }
    public static String deviceName()     { return get("device.name", "Android Emulator"); }
    public static String udid()           { return get("device.udid"); }
    public static String platformVersion(){ return get("platform.version"); }
    public static Duration explicitWait() { return seconds("wait.explicit.seconds", 15); }
    public static Duration newCommandTimeout() { return seconds("appium.newCommandTimeout.seconds", 120); }
    public static int retryCount()        { return Integer.parseInt(get("retry.count", "0")); }
}
