package com.saucedemo.data;

import java.util.List;

/** Users and products of SauceDemo. The logins are the public ones shown on its login page. */
public final class TestData {

    public static final String VALID_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String VALID_PASSWORD = "secret_sauce";

    public static final List<Product> PRODUCTS = List.of(
            new Product("Sauce Labs Backpack", "$29.99"),
            new Product("Sauce Labs Bike Light", "$9.99"),
            new Product("Sauce Labs Bolt T-Shirt", "$15.99"),
            new Product("Sauce Labs Fleece Jacket", "$49.99"),
            new Product("Sauce Labs Onesie", "$7.99"),
            new Product("Test.allTheThings() T-Shirt (Red)", "$15.99"));

    private TestData() {
    }

    public record Product(String name, String price) {
    }
}
