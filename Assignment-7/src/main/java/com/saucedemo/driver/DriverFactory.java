package com.saucedemo.driver;

import com.saucedemo.utils.ConfigReader;
import java.util.Map;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Starts and stops the browser. Selenium Manager finds the matching driver by itself.
 * Each thread keeps its own browser, so tests can run in parallel.
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    // Chrome's password popups would cover the page after login
    private static final Map<String, Object> NO_PASSWORD_POPUPS = Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false);

    private DriverFactory() {
    }

    public static void startDriver() {
        WebDriver driver = createDriver(ConfigReader.get("browser"), ConfigReader.getBoolean("headless"));
        DRIVER.set(driver);
        driver.manage().window().setSize(new Dimension(1366, 768));
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            DRIVER.remove();
            driver.quit();
        }
    }

    private static WebDriver createDriver(String browser, boolean headless) {
        switch (browser.toLowerCase()) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("prefs", NO_PASSWORD_POPUPS);
                if (headless) {
                    options.addArguments("--headless=new");
                }
                return new ChromeDriver(options);
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.setExperimentalOption("prefs", NO_PASSWORD_POPUPS);
                if (headless) {
                    options.addArguments("--headless=new");
                }
                return new EdgeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless");
                }
                return new FirefoxDriver(options);
            }
            default -> throw new IllegalArgumentException("Unknown browser: " + browser);
        }
    }
}
