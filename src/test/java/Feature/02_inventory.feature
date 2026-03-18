@loggedin @inventory
Feature: Inventory / Add to Cart
  As a logged-in user
  I want to add products to the cart
  So that I can purchase them

  Scenario: Add a product to the cart
    Given user is logged into the application
    When user clicks add to cart for "Sauce Labs Backpack"
    Then the cart badge should show "1"

  # IMPROVEMENT: Verify inventory page loads correctly
  Scenario: Inventory page displays products
    Given user is logged into the application
    Then the inventory page title should be "Products"
    And the inventory page should display 6 products
