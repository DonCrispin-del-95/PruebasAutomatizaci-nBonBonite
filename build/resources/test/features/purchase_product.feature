#Autor: Andres Guzman
@stories
Feature: Purchase a product


  @Purchase
  Scenario: Successful product purchase
    Given the user is logged in
    When the user searches for a product
    And adds the selected product to the cart
    And completes the checkout information
    Then the purchase should be confirmed