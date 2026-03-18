@loggedin @removecart
Feature: Remove Product from Cart
  As a logged-in user
  I want to remove products from the cart
  So that I can manage my cart items

  Scenario: Remove a product from the cart
    Given user is logged into the application
    When user clicks add to cart for "Sauce Labs Backpack"
    Then the cart badge should show "1"
    When user clicks remove for "Sauce Labs Backpack"
    Then the cart badge should disappear
