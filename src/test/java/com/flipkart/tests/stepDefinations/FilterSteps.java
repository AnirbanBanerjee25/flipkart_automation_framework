package com.flipkart.tests.stepDefinations;

import com.flipkart.pages.SearchPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class FilterSteps {

    // Using your static driver directly
    SearchPage searchPage = new SearchPage(Hooks.driver);

    @And("the user selects brand filter {string}")
    public void selectBrand(String brand) {
        searchPage.selectBrand(brand);
    }
    @And("the user sorts the results by {string}")
    public void sortResults(String sortOption) {
        // This will now work for "Price -- Low to High", "Popularity", etc.
        searchPage.sortBy(sortOption);
    }

    @Then("the results should display products from {string}")
    public void verifyBrandFilter(String expectedBrand) {
        String currentUrl = Hooks.driver.getCurrentUrl();
        // Flipkart typically updates the URL parameter when a filter is applied
        Assert.assertTrue("URL does not contain the selected brand!",
                currentUrl.toLowerCase().contains(expectedBrand.toLowerCase()));

        System.out.println("Success! Verified filtered results for: " + expectedBrand);
    }
    @And("the results should be sorted by price")
    public void verifySorting() {
        java.util.List<Integer> prices = searchPage.getDisplayedPrices();

        Assert.assertFalse("No products found!", prices.isEmpty());

        // Check if list is sorted
        for (int i = 0; i < prices.size() - 1; i++) {
            boolean isSorted = prices.get(i) <= prices.get(i + 1);
            Assert.assertTrue("Sorting failed! Price at index " + i + " (" + prices.get(i) +
                    ") is higher than " + prices.get(i+1), isSorted);
        }
        System.out.println(prices);
        System.out.println("Validation Passed: " + prices.size() + " products are correctly sorted.");
    }

}