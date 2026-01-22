package com.saucedemo.automation.models;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    private CartPage() {}

    public static final Target CART_ICON = Target.the("shopping cart icon")
            .located(By.cssSelector("a.shopping_cart_link"));

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button")
            .located(By.id("checkout"));

    // Remove button uses the product name, not generic selector
    public static final Target REMOVE_BACKPACK_BUTTON = Target.the("remove backpack button")
            .located(By.id("remove-sauce-labs-backpack"));

    public static final Target REMOVE_BIKE_LIGHT_BUTTON = Target.the("remove bike light button")
            .located(By.id("remove-sauce-labs-bike-light"));

    public static final Target CART_BADGE = Target.the("shopping cart badge")
            .located(By.className("shopping_cart_badge"));
}