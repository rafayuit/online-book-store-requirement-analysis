package com.saucedemo.listeners;

import com.saucedemo.driver.DriverFactory;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Saves a screenshot in target/screenshots when a test fails. */
public class ScreenshotListener implements ITestListener {

    private static final Path FOLDER = Path.of("target", "screenshots");

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            return;
        }
        Path file = FOLDER.resolve(result.getName() + "-" + System.nanoTime() + ".png");
        try {
            Files.createDirectories(FOLDER);
            Files.write(file, ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            System.out.println("Screenshot saved: " + file);
        } catch (IOException | WebDriverException e) {
            System.err.println("Could not save a screenshot: " + e.getMessage());
        }
    }
}
