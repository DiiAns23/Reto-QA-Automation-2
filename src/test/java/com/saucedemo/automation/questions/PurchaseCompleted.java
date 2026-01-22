package com.saucedemo.automation.questions;

import com.saucedemo.automation.models.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class PurchaseCompleted implements Question<Boolean> {

    public static PurchaseCompleted successfully() {
        return new PurchaseCompleted();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return CheckoutPage.SUCCESS_MESSAGE.resolveFor(actor).isVisible();
    }
}
