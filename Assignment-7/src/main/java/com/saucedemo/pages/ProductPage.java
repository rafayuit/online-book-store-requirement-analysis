package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The page of a single product. */
public class ProductPage extends BasePage {

    public static final String PATH = "/inventory-item.html";

    private final By name = byTest("inventory-item-name");
    private final By price = byTest("inventory-item-price");
    private final By description = byTest("inventory-item-desc");
    private final By image = By.cssSelector("img.inventory_details_img");
    private final By addToCartButton = byTest("add-to-cart");
    private final By removeButton = byTest("remove");
    private final By backButton = byTest("back-to-products");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage waitUntilOpen() {
        actions.waitForUrlContains(PATH);
        actions.waitForVisible(name);
        return this;
    }

    public String getName() {
        return actions.getText(name);
    }

    public String getPrice() {
        return actions.getText(price);
    }

    public String getDescription() {
        return actions.getText(description);
    }

    public boolean isImageLoaded() {
        return actions.isImageLoaded(image);
    }

    /** SauceDemo has no stock label. A product is available when it can be added to the cart. */
    public boolean isAvailable() {
        return actions.waitForClickable(addToCartButton).isEnabled();
    }

    public void addToCart() {
        actions.click(addToCartButton);
    }

    public boolean isRemoveButtonVisible() {
        return actions.waitForVisible(removeButton).isDisplayed();
    }

    public InventoryPage goBack() {
        actions.click(backButton);
        return new InventoryPage(driver).waitUntilOpen();
    }
}
