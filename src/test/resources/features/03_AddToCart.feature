Feature: Flipkart Add to Cart Functionality

  Background:
    Given the user navigates to the Flipkart homepage
    And closes the initial popup if it appears
    And the user searches for the product "Macbook"

  Scenario: Guest user is prompted to login when adding a product to the cart
    When the user clicks on the first product in the search results
    And the user switches to the new product tab
    And clicks the Add to Cart button
    Then the user should be prompted to login to continue