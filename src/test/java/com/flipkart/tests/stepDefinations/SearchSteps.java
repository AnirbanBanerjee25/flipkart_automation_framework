package com.flipkart.tests.stepDefinations;

import com.flipkart.pages.SearchPage;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class SearchSteps {

    // Declare the variable at the class level so all steps can use it
    SearchPage searchPage;

    @When("the user searches for the product {string}")
    public void the_user_searches_for_the_product(String product) {
        // Initialize it HERE to guarantee it grabs the fresh browser session for this scenario
        searchPage = new SearchPage(Hooks.driver);
        searchPage.enterSearchTermAndSubmit(product);
    }

    @Then("the search results page should display relevant items for {string}")
    public void the_search_results_page_should_display_relevant_items_for(String product) {
        boolean isDisplayed = searchPage.areSearchResultsDisplayed(product);
        Assert.assertTrue("The search results did not load for product: " + product, isDisplayed);
    }
}