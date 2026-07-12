Feature: Search Filtering and Sorting

  Scenario: Filter by Brand and Sort by Price
    Given the user navigates to the Flipkart homepage
    When the user searches for the product "Headphones"
    And the user selects brand filter "Sony"
    And the user sorts the results by "Price -- Low to High"
    Then the results should display products from "Sony"
    And the results should be sorted by price