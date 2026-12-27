package com.saucedemo.pages;

import java.math.BigDecimal;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** The products page, which is also the homepage after login. */
public class InventoryPage extends BasePage {

    public static final String PATH = "/inventory.html";

    private final By title = byTest("title");
    private final By logo = By.className("app_logo");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By menuLinks = By.cssSelector(".bm-item-list a");
    private final By logoutLink = byTest("logout-sidebar-link");
    private final By cartLink = byTest("shopping-cart-link");
    private final By cartBadge = byTest("shopping-cart-badge");
    private final By sortDropdown = byTest("product-sort-container");
    private final By products = byTest("inventory-item");
    private final By productName = byTest("inventory-item-name");
    private final By productPrice = byTest("inventory-item-price");
    private final By productDescription = byTest("inventory-item-desc");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the page by its address, without logging in first. */
    public void openDirectly() {
        openPath(PATH);
    }

    public InventoryPage waitUntilOpen() {
        actions.waitForUrlContains(PATH);
        actions.waitForVisible(title);
        return this;
    }

    public String getTitle() {
        return actions.getText(title);
    }

    public String getLogoText() {
        return actions.getText(logo);
    }

    public boolean isMenuButtonVisible() {
        return actions.isDisplayed(menuButton);
    }

    public boolean isCartVisible() {
        return actions.isDisplayed(cartLink);
    }

    public boolean isSortDropdownVisible() {
        return actions.isDisplayed(sortDropdown);
    }

    /** SauceDemo does not show the user's name, it only keeps it in this cookie. */
    public String getLoggedInUser() {
        Cookie cookie = driver.manage().getCookieNamed("session-username");
        return cookie == null ? null : cookie.getValue();
    }

    public InventoryPage openMenu() {
        actions.click(menuButton);
        actions.waitForClickable(logoutLink);
        return this;
    }

    public List<String> getMenuLinks() {
        return actions.getTexts(menuLinks);
    }

    public LoginPage logout() {
        openMenu();
        actions.click(logoutLink);
        return new LoginPage(driver);
    }

    public List<String> getProductNames() {
        return actions.getTexts(productName);
    }

    public List<BigDecimal> getProductPrices() {
        return actions.getTexts(productPrice).stream()
                .map(price -> new BigDecimal(price.replace("$", "")))
                .toList();
    }

    public String getPriceOf(String name) {
        return productCard(name).findElement(productPrice).getText();
    }

    public String getDescriptionOf(String name) {
        return productCard(name).findElement(productDescription).getText();
    }

    public void sortBy(String optionText) {
        actions.selectByText(sortDropdown, optionText);
    }

    public ProductPage openProduct(String name) {
        productCard(name).findElement(productName).click();
        return new ProductPage(driver).waitUntilOpen();
    }

    public String getCartCount() {
        return actions.getText(cartBadge);
    }

    // The whole card (name, description, price, button) of one product
    private WebElement productCard(String name) {
        return actions.waitForAllVisible(products).stream()
                .filter(card -> card.findElement(productName).getText().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Product is not in the list: " + name));
    }
}
