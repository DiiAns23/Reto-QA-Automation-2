package com.saucedemo.automation.questions;

import com.saucedemo.automation.models.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class InventoryIsVisible implements Question<Boolean> {

    public static InventoryIsVisible displayed() {
        return new InventoryIsVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return InventoryPage.PRODUCT_TITLE.resolveFor(actor).isVisible();
    }
}
