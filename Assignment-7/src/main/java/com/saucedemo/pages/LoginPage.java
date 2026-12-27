package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public static final String PATH = "/";

    private final By usernameField = byTest("username");
    private final By passwordField = byTest("password");
    private final By loginButton = byTest("login-button");
    private final By errorMessage = byTest("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        openPath(PATH);
        return this;
    }

    /** Fills in the form and submits it. The result can be the products page or an error. */
    public void submit(String username, String password) {
        actions.type(usernameField, username);
        actions.type(passwordField, password);
        actions.click(loginButton);
    }

    /** Login that is expected to work. */
    public InventoryPage loginAs(String username, String password) {
        submit(username, password);
        return new InventoryPage(driver).waitUntilOpen();
    }

    public String getErrorMessage() {
        return actions.getText(errorMessage);
    }

    public boolean isLoginButtonVisible() {
        return actions.waitForVisible(loginButton).isDisplayed();
    }
}
