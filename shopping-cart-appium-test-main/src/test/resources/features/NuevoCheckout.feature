@NuevoCheckout
Feature: Nuevo proceso de compra

Scenario: No permitir compra sin direccion
Given que el usuario tiene productos en el carrito
When procede al checkout
And confirma la compra
Then deberia ver mensaje de direccion requerida