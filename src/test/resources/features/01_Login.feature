Feature: Flipkart Login Functionality

  Scenario: User initiates login with a valid mobile number
    Given the user navigates to the Flipkart homepage
    And closes the initial popup if it appears
    When the user clicks on the main Login button
    And enters the mobile number "9339826922"
    And clicks on the Request OTP button
    Then the OTP entry field should be visible