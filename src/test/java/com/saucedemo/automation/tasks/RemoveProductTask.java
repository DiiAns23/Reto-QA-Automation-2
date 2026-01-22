package com.saucedemo.automation.tasks;

import com.saucedemo.automation.models.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class RemoveProductTask implements Task {

    public static RemoveProductTask fromCart() {
        return Tasks.instrumented(RemoveProductTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.CART_ICON),
                Click.on(CartPage.REMOVE_BACKPACK_BUTTON)
        );
    }
}