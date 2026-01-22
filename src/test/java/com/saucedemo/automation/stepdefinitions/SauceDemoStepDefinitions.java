package com.saucedemo.automation.stepdefinitions;

import com.saucedemo.automation.questions.*;
import com.saucedemo.automation.tasks.*;
import com.saucedemo.automation.utils.TestEnvironment;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class SauceDemoStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }


    @After
    public void afterScenario() {
        OnStage.drawTheCurtain();
    }

    // ==================== GIVEN Steps ====================

    @Given("el usuario ingresa a SauceDemo")
    public void elUsuarioIngresaASauceDemo() {
        OnStage.theActorCalled("QA User").attemptsTo(
                OpenSauceDemo.page()
        );
    }

    @Given("el usuario inicia sesion correctamente")
    public void elUsuarioIniciaSesionCorrectamente() {
        OnStage.theActorCalled("QA User").attemptsTo(
                OpenSauceDemo.page(),
                LoginTask.withCredentials(
                        TestEnvironment.username(),
                        TestEnvironment.password()
                )
        );
    }

    @Given("el usuario tiene un producto en el carrito")
    public void elUsuarioTieneUnProductoEnElCarrito() {
        OnStage.theActorCalled("QA User").attemptsTo(
                OpenSauceDemo.page(),
                LoginTask.withCredentials(
                        TestEnvironment.username(),
                        TestEnvironment.password()
                ),
                AddProductTask.firstProduct()
        );
    }

    // ==================== WHEN Steps ====================

    @When("inicia sesion con credenciales validas")
    public void iniciaSesionValida() {
        theActorInTheSpotlight().attemptsTo(
                LoginTask.withCredentials(
                        TestEnvironment.username(),
                        TestEnvironment.password()
                )
        );
    }

    @When("inicia sesion con credenciales invalidas")
    public void iniciaSesionInvalida() {
        theActorInTheSpotlight().attemptsTo(
                LoginTask.withCredentials("locked_out_user", "wrong_pass")
        );
    }

    @When("agrega un producto al carrito")
    public void agregaProducto() {
        theActorInTheSpotlight().attemptsTo(
                AddProductTask.firstProduct()
        );
    }

    @When("agrega dos productos al carrito")
    public void agregaDosProductosAlCarrito() {
        theActorInTheSpotlight().attemptsTo(
                AddProductTask.firstProduct(),
                AddProductTask.secondProduct()
        );
    }

    @When("elimina un producto")
    public void eliminaUnProducto() {
        theActorInTheSpotlight().attemptsTo(
                RemoveProductTask.fromCart()
        );
    }

    @When("finaliza la compra")
    public void finalizaCompra() {
        theActorInTheSpotlight().attemptsTo(
                CheckoutTask.completePurchase()
        );
    }

    // ==================== THEN Steps ====================

    @Then("debe ver el catalogo de productos")
    public void debeVerCatalogo() {
        theActorInTheSpotlight().should(
                seeThat(InventoryIsVisible.displayed(), is(true))
        );
    }

    @Then("debe ver un mensaje de error")
    public void debeVerError() {
        theActorInTheSpotlight().should(
                seeThat(ErrorMessageIsVisible.displayed(), is(true))
        );
    }

    @Then("el carrito debe contener el producto")
    public void carritoContieneProducto() {
        theActorInTheSpotlight().should(
                seeThat(CartContainsProduct.check(), is(true))
        );
    }

    @Then("debe ver el mensaje de compra exitosa")
    public void compraExitosa() {
        theActorInTheSpotlight().should(
                seeThat(PurchaseCompleted.successfully(), is(true))
        );
    }

    @Then("la compra debe completarse exitosamente")
    public void compraCompletadaExitosamente() {
        theActorInTheSpotlight().should(
                seeThat(PurchaseCompleted.successfully(), is(true))
        );
    }
}