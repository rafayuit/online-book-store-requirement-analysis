package com.saucedemo.pages;

import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.ElementActions;
import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Parts shared by all page objects. */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    /** Path of the open page, e.g. /inventory.html */
    public String getPath() {
        return URI.create(driver.getCurrentUrl()).getPath();
    }

    protected void openPath(String path) {
        driver.get(ConfigReader.get("baseUrl") + path);
    }

    /** SauceDemo marks its elements with a data-test attribute. */
    protected static By byTest(String name) {
        return By.cssSelector("[data-test='" + name + "']");
    }
}
