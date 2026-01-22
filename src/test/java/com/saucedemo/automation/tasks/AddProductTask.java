package com.saucedemo.automation.tasks;

import com.saucedemo.automation.models.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class AddProductTask implements Task {

    private final ProductType productType;

    public enum ProductType {
        FIRST, SECOND
    }

    public AddProductTask(ProductType productType) {
        this.productType = productType;
    }

    public static AddProductTask firstProduct() {
        return Tasks.instrumented(AddProductTask.class, ProductType.FIRST);
    }

    public static AddProductTask secondProduct() {
        return Tasks.instrumented(AddProductTask.class, ProductType.SECOND);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        switch (productType) {
            case FIRST:
                actor.attemptsTo(
                        Click.on(InventoryPage.FIRST_ADD_TO_CART_BUTTON)
                );
                break;
            case SECOND:
                actor.attemptsTo(
                        Click.on(InventoryPage.SECOND_ADD_TO_CART_BUTTON)
                );
                break;
        }
    }
}