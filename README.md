# Reto Técnico Analista Frontend - Saucedemo

Proyecto de automatización de pruebas para saucedemo utilizando Selenium WebDriver, Java,
Gradle, Cucumber, Serenity BDD y Screenplay BDD.

## Requisitos Previos

- Java JDK 17
- Gradle 9
- IntelliJ IDEA

## Estructura del Proyecto

```
src/
└── test/
    ├── java/
    │   └── com/saucedemo/automation/
    │       ├── interactions      # ResInteraction
    │       ├── models
    │       ├── questions
    │       ├── runners           # CucumberTestSuite (Cucumber)
    │       ├── stepdefinitions   # UsuariosStepDefinitions (Screenplay)
    │       ├── tasks
    │       └── utils             # Obtencion de variables
    │
    └── resources/
        ├── features/             # Archivos .feature (Gherkin)
        └── serenity.conf         # Configuración de Serenity
```

## Configuración

### 1. Clonar el repositorio

```bash
git clone <url-repositorio>
cd QA2
```

### 2. Instalar dependencias

```bash
gradle clean build -x test

```


## Escenarios

El proyecto incluye 5 escenarios principales:

1. **Inicio se sesión - Success** - Valida que el login sea exitoso
2. **Inicio de sesión - Error** - Valida que el login se erróneo
3. **Añadir producto al carrito** - Realiza un inicio sesión y agregar un producto al carrito
4. **Finaliza compra** - Valida que se realice una compra exitosa
5. **Múltiples productos** - Realiza una compra exitosa con múltiples productos

## Ejecución

### Ejecutar todas las pruebas

```bash
$env:SAUCE_USERNAME="standard_user"
$env:SAUCE_PASSWORD="secret_sauce"
gradle clean test
```

Los reportes se generan en: `target/site/serenity/index.html`

## Visualizar Reportes

Después de ejecutar las pruebas, abre el reporte en tu navegador:

```bash
# Linux/Mac
open target/site/serenity/index.html

# Windows
start target/site/serenity/index.html
```

## Patrón Screenplay

El proyecto implementa el patrón Screenplay con los siguientes componentes:

### Interactions
- **ClickOn**: Realiza click sobre los elementos

### Questions
- **CartCointainsProduct**: Valida que sume el contador en el carrito
- **ErrorMessageIsVisible**: Valida que se muestre el mensaje de error
- **InventoryIsVisible**: Valida que se encuentre en la página de inventario
- **PurchaseCompleted**: Valida que la compra sea exitosa

### Tasks
- **AddProduct**: Agrega un producto al carrito
- **CheckoutTask**: Realiza el llenado de campos de checkout
- **LoginTask**: Realiza la función de login
- **OpenSauceDemo**: Abre la página de saucedemo
- **RemoveProductTask**: Elimina un producto del carrito

## Ejemplo de Uso

```java
// Given - Configuración
@Given("el usuario ingresa a SauceDemo")
public void elUsuarioIngresaASauceDemo() {
    OnStage.theActorCalled("QA User").attemptsTo(
            OpenSauceDemo.page()
    );
}
// When - Acción
@When("inicia sesion con credenciales validas")
public void iniciaSesionValida() {
    theActorInTheSpotlight().attemptsTo(
            LoginTask.withCredentials(
                    TestEnvironment.username(),
                    TestEnvironment.password()
            )
    );
}

// Then - Validación
@Then("debe ver el catalogo de productos")
public void debeVerCatalogo() {
    theActorInTheSpotlight().should(
            seeThat(InventoryIsVisible.displayed(), is(true))
    );
}
```

## Dependencias Principales

- **Serenity BDD**: 4.0.1
- **Cucumber**: 7.14.0
- **Selenium WebDriver**: 5.6.2
- **JUnit 5**: 5.10.0


## Autor

Proyecto desarrollado como parte del Reto Técnico QA Automation por Diego Obín

## Contacto

Para dudas o consultas: dobin@bdgsa.net

## Licencia

Este proyecto es parte de una evaluación técnica.