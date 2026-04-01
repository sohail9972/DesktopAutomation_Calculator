package com.calc.automation.utils;

import io.appium.java_client.windows.WindowsDriver;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.remote.DesiredCapabilities;

public final class DriverManager {

    private static final String WIN_APP_DRIVER_URL = "http://127.0.0.1:4723";
    private static final ThreadLocal<WindowsDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WindowsDriver createDriver() throws MalformedURLException {
        if (DRIVER.get() == null) {
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("platformName", "Windows");
            capabilities.setCapability("deviceName", "WindowsPC");
            capabilities.setCapability("app", "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App");

            DRIVER.set(new WindowsDriver(new URL(WIN_APP_DRIVER_URL), capabilities));
        }

        return DRIVER.get();
    }

    public static WindowsDriver getDriver() {
        WindowsDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Driver has not been initialized. Call createDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        WindowsDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
