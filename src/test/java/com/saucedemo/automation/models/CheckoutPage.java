package com.saucedemo.automation.models;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage {

    private CheckoutPage() {}

    // Checkout Step One
    public static final Target FIRST_NAME = Target.the("first name input")
            .located(By.id("first-name"));

    public static final Target LAST_NAME = Target.the("last name input")
            .located(By.id("last-name"));

    public static final Target POSTAL_CODE = Target.the("postal code input")
            .located(By.id("postal-code"));

    public static final Target CONTINUE_BUTTON = Target.the("continue button")
            .located(By.id("continue"));

    // Checkout Step Two
    public static final Target FINISH_BUTTON = Target.the("finish button")
            .located(By.id("finish"));

    // Success Page
    public static final Target SUCCESS_MESSAGE = Target.the("order success message")
            .located(By.className("complete-header"));
}
