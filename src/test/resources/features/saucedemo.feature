Feature: Compra de productos en SauceDemo

  Scenario: Inicio de sesion exitoso
    Given el usuario ingresa a SauceDemo
    When inicia sesion con credenciales validas
    Then debe ver el catalogo de productos

  Scenario: Inicio de sesion fallido
    Given el usuario ingresa a SauceDemo
    When inicia sesion con credenciales invalidas
    Then debe ver un mensaje de error

  Scenario: Anadir un producto al carrito
    Given el usuario inicia sesion correctamente
    When agrega un producto al carrito
    Then el carrito debe contener el producto

  Scenario: Finalizar compra con un producto
    Given el usuario tiene un producto en el carrito
    When finaliza la compra
    Then debe ver el mensaje de compra exitosa

  Scenario: Anadir multiples productos y eliminar uno
    Given el usuario inicia sesion correctamente
    When agrega dos productos al carrito
    And elimina un producto
    And finaliza la compra
    Then la compra debe completarse exitosamente
