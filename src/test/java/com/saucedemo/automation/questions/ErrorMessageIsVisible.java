package com.saucedemo.automation.questions;

import com.saucedemo.automation.models.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ErrorMessageIsVisible implements Question<Boolean> {

    public static ErrorMessageIsVisible displayed() {
        return new ErrorMessageIsVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginPage.ERROR_MESSAGE.resolveFor(actor).isVisible();
    }
}
