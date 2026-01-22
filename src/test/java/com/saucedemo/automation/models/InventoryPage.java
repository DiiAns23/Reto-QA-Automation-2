package com.saucedemo.automation.models;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class InventoryPage {

    private InventoryPage() {}

    public static final Target PRODUCT_TITLE = Target.the("inventory page title")
            .located(By.className("title"));

    public static final Target FIRST_ADD_TO_CART_BUTTON = Target.the("add first product to cart")
            .located(By.cssSelector("button[data-test='add-to-cart-sauce-labs-backpack']"));

    public static final Target SECOND_ADD_TO_CART_BUTTON = Target.the("add second product to cart")
            .located(By.cssSelector("button[data-test='add-to-cart-sauce-labs-bike-light']"));
}
