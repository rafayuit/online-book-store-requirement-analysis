package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.saucedemo.base.BaseTest;
import com.saucedemo.data.TestData;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import java.util.List;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginSuccessTest extends BaseTest {

    @Test(description = "Valid login opens the homepage for that user")
    public void validLoginOpensHomepage() {
        InventoryPage homepage = loginAsValidUser();

        assertEquals(homepage.getPath(), InventoryPage.PATH);
        assertEquals(homepage.getTitle(), "Products");
        assertEquals(homepage.getLoggedInUser(), TestData.VALID_USER);
    }

    @Test(description = "The homepage shows its main elements")
    public void homepageShowsMainElements() {
        InventoryPage homepage = loginAsValidUser();

        // Soft assertions report every missing element, not only the first one
        SoftAssert softly = new SoftAssert();
        softly.assertEquals(homepage.getLogoText(), "Swag Labs", "Logo");
        softly.assertTrue(homepage.isMenuButtonVisible(), "Menu button is visible");
        softly.assertTrue(homepage.isCartVisible(), "Cart is visible");
        softly.assertTrue(homepage.isSortDropdownVisible(), "Sort dropdown is visible");
        softly.assertEquals(homepage.getProductNames().size(), TestData.PRODUCTS.size(), "Number of products");
        softly.assertAll();
    }

    @Test(description = "The navigation menu has all its links")
    public void menuShowsAllLinks() {
        InventoryPage homepage = loginAsValidUser().openMenu();

        assertEquals(homepage.getMenuLinks(),
                List.of("All Items", "Dynamic Catalog", "About", "Logout", "Reset App State"));
    }

    @Test(description = "Logout returns to the login page")
    public void logoutReturnsToLoginPage() {
        LoginPage loginPage = loginAsValidUser().logout();

        assertTrue(loginPage.isLoginButtonVisible());
        assertEquals(loginPage.getPath(), LoginPage.PATH);
    }
}
