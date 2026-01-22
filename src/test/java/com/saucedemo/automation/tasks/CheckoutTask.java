package com.saucedemo.automation.tasks;

import com.saucedemo.automation.models.CartPage;
import com.saucedemo.automation.models.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class CheckoutTask implements Task {

    public static CheckoutTask completePurchase() {
        return Tasks.instrumented(CheckoutTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.CART_ICON),
                Click.on(CartPage.CHECKOUT_BUTTON),
                Enter.theValue("Juan").into(CheckoutPage.FIRST_NAME),
                Enter.theValue("Perez").into(CheckoutPage.LAST_NAME),
                Enter.theValue("110111").into(CheckoutPage.POSTAL_CODE),
                Click.on(CheckoutPage.CONTINUE_BUTTON),
                Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }
}
