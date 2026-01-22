package com.saucedemo.automation.models;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    private LoginPage() {
        // Prevent instantiation
    }

    public static final Target USERNAME = Target.the("username input")
            .located(By.id("user-name"));

    public static final Target PASSWORD = Target.the("password input")
            .located(By.id("password"));

    public static final Target LOGIN_BUTTON = Target.the("login button")
            .located(By.id("login-button"));

    public static final Target ERROR_MESSAGE = Target.the("login error message")
            .located(By.cssSelector("h3[data-test='error']"));
}
