package com.flipkart.tests.stepDefinations;

import com.flipkart.pages.SearchPage;
import com.flipkart.pages.ProductPage;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class CartSteps {

    // We need both pages here because the scenario crosses over from Search to Product
    SearchPage searchPage = new SearchPage(Hooks.driver);
    ProductPage productPage;

    @When("the user clicks on the first product in the search results")
    public void the_user_clicks_on_the_first_product() {
        searchPage.clickFirstProduct();
    }

    @When("the user switches to the new product tab")
    public void the_user_switches_to_the_new_product_tab() {
        // Initialize the new page inside the step to ensure it uses the active driver
        productPage = new ProductPage(Hooks.driver);

        // This triggers the logic to shift Selenium's focus to the newly opened tab!
        productPage.switchToNewTab();
    }

    @When("clicks the Add to Cart button")
    public void clicks_the_add_to_cart_button() {
        productPage.clickAddToCart();
    }

    @Then("the user should be prompted to login to continue")
    public void the_user_should_be_prompted_to_login_to_continue() {
        boolean isLoginPromptVisible = productPage.isLoginPromptDisplayed();
        Assert.assertTrue("The login prompt was NOT displayed for the guest user!", isLoginPromptVisible);
    }
}