Feature: Flipkart Product Search Functionality

  Background:
    Given the user navigates to the Flipkart homepage
    And closes the initial popup if it appears

  # 1. Change 'Scenario' to 'Scenario Outline'
  Scenario Outline: User searches for multiple specific products
    # 2. Replace "Macbook" with the variable <product>
    When the user searches for the product "<product>"
    Then the search results page should display relevant items for "<product>"

    # 3. Add the Examples table with your test data
    Examples:
      | product |
      | Macbook |
      | Mobiles |
      | Godzilla|