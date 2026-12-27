package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.saucedemo.base.BaseTest;
import com.saucedemo.data.TestData;
import com.saucedemo.data.TestData.Product;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.ProductPage;
import java.math.BigDecimal;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ProductTest extends BaseTest {

    @DataProvider(parallel = true)
    public Object[][] products() {
        return TestData.PRODUCTS.stream()
                .map(product -> new Object[] {product})
                .toArray(Object[][]::new);
    }

    @Test(description = "The list shows every product with the correct price")
    public void listShowsAllProductsWithPrices() {
        InventoryPage inventory = loginAsValidUser();

        assertEquals(inventory.getProductNames(), TestData.PRODUCTS.stream().map(Product::name).toList());
        for (Product product : TestData.PRODUCTS) {
            assertEquals(inventory.getPriceOf(product.name()), product.price(), "Price of " + product.name());
        }
    }

    @Test(dataProvider = "products", description = "The product page shows the correct details")
    public void productPageShowsDetails(Product product) {
        InventoryPage inventory = loginAsValidUser();
        String descriptionInList = inventory.getDescriptionOf(product.name());
        ProductPage productPage = inventory.openProduct(product.name());

        SoftAssert softly = new SoftAssert();
        softly.assertEquals(productPage.getName(), product.name(), "Name");
        softly.assertEquals(productPage.getPrice(), product.price(), "Price");
        softly.assertFalse(productPage.getDescription().isBlank(), "Description is empty");
        softly.assertEquals(productPage.getDescription(), descriptionInList, "Description");
        softly.assertTrue(productPage.isImageLoaded(), "Image is loaded");
        softly.assertTrue(productPage.isAvailable(), "Product is available");
        softly.assertAll();
    }

    @Test(description = "An available product can be added to the cart")
    public void productCanBeAddedToCart() {
        InventoryPage inventory = loginAsValidUser();
        ProductPage productPage = inventory.openProduct(TestData.PRODUCTS.get(0).name());
        productPage.addToCart();

        assertTrue(productPage.isRemoveButtonVisible());
        assertEquals(productPage.goBack().getCartCount(), "1");
    }

    @Test(description = "The back button returns to the product list")
    public void backButtonReturnsToList() {
        InventoryPage inventory = loginAsValidUser()
                .openProduct(TestData.PRODUCTS.get(0).name())
                .goBack();

        assertEquals(inventory.getPath(), InventoryPage.PATH);
        assertEquals(inventory.getProductNames().size(), TestData.PRODUCTS.size());
    }

    @Test(description = "Products can be sorted by price from low to high")
    public void productsCanBeSortedByPrice() {
        InventoryPage inventory = loginAsValidUser();
        List<BigDecimal> expected = inventory.getProductPrices().stream().sorted().toList();
        inventory.sortBy("Price (low to high)");

        assertEquals(inventory.getProductPrices(), expected);
    }
}
