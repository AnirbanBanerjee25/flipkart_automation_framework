package com.flipkart.tests.stepDefinations;

import com.flipkart.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class LoginSteps {

    // Initialize the Page Object using the static driver from Hooks
    LoginPage loginPage = new LoginPage(Hooks.driver);

    @Given("the user navigates to the Flipkart homepage")
    public void the_user_navigates_to_the_flipkart_homepage() {
        Hooks.driver.get("https://www.flipkart.com/");
    }

    @Given("closes the initial popup if it appears")
    public void closes_the_initial_popup_if_it_appears() {
        // This handles the annoying popup right when the site loads
        loginPage.closeLoginPopup();
    }

    @When("the user clicks on the main Login button")
    public void the_user_clicks_on_the_main_login_button() {
        // Explicitly clicks the login link on the Flipkart header
        loginPage.clickLoginLink();
    }

    @When("enters the mobile number {string}")
    public void the_user_enters_the_mobile_number(String mobile) {
        // Enters the number into the newly opened form
        loginPage.enterMobileNumber(mobile);
    }

    @When("clicks on the Request OTP button")
    public void clicks_on_the_request_otp_button() {
        loginPage.clickRequestOtp();
    }

    @Then("the OTP entry field should be visible")
    public void the_otp_entry_field_should_be_visible() {
        boolean isVisible = loginPage.isOtpScreenVisible();
        Assert.assertTrue("The OTP screen did not appear as expected.", isVisible);
    }
}