package com.saucedemo.tests;

import static com.saucedemo.data.TestData.LOCKED_OUT_USER;
import static com.saucedemo.data.TestData.VALID_PASSWORD;
import static com.saucedemo.data.TestData.VALID_USER;
import static org.testng.Assert.assertEquals;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginFailureTest extends BaseTest {

    private static final String NO_MATCH =
            "Epic sadface: Username and password do not match any user in this service";

    @DataProvider(parallel = true)
    public Object[][] invalidLogins() {
        return new Object[][] {
            {"wrong password", VALID_USER, "wrong_password", NO_MATCH},
            {"wrong username", "unknown_user", VALID_PASSWORD, NO_MATCH},
            {"empty username", "", VALID_PASSWORD, "Epic sadface: Username is required"},
            {"empty password", VALID_USER, "", "Epic sadface: Password is required"},
            {"locked out user", LOCKED_OUT_USER, VALID_PASSWORD,
                "Epic sadface: Sorry, this user has been locked out."},
        };
    }

    @Test(dataProvider = "invalidLogins", description = "Invalid login shows an error and stays on the login page")
    public void invalidLoginShowsError(String scenario, String username, String password, String expectedError) {
        LoginPage loginPage = openLoginPage();
        loginPage.submit(username, password);

        assertEquals(loginPage.getErrorMessage(), expectedError, "Error message for " + scenario);
        assertEquals(loginPage.getPath(), LoginPage.PATH, "Page after " + scenario);
    }

    @Test(description = "The products page cannot be opened without login")
    public void productsPageNeedsLogin() {
        new InventoryPage(driver()).openDirectly();
        LoginPage loginPage = new LoginPage(driver());

        assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in.");
        assertEquals(loginPage.getPath(), LoginPage.PATH);
    }
}
