package com.saucedemo.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CartContainsProduct implements Question<Boolean> {

    private static final Target CART_BADGE = Target.the("shopping cart badge")
            .located(By.className("shopping_cart_badge"));

    public static CartContainsProduct check() {
        return new CartContainsProduct();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            // Wait a bit for the badge to appear
            actor.attemptsTo(
                    WaitUntil.the(CART_BADGE, isVisible()).forNoMoreThan(5).seconds()
            );
            return CART_BADGE.resolveFor(actor).isVisible();
        } catch (Exception e) {
            // If badge is not present after waiting, cart is empty
            return false;
        }
    }
}