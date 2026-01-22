package com.saucedemo.automation.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class CucumberSerenityHooks {

    @Before
    public void setupSerenity(Scenario scenario) {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void tearDown(Scenario scenario) {
        OnStage.drawTheCurtain();
    }
}