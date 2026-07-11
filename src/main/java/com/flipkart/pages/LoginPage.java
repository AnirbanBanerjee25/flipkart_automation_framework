package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait; // Added a class-level wait for cleaner code

    // 1. Locators (Your exact XPaths, untouched)
    private By loginLink = By.xpath("//a[@title='Login']");
    private By mobileNumberInput = By.xpath("//form//input[@class='c3Bd2c yXUQVt']");
    private By requestOtpButton = By.xpath("//button[contains(text(), 'Request OTP')]");
    private By otpScreenHeader = By.xpath("//div[contains(text(),'Please enter the OTP sent to')]");
    private By closePopupButton = By.xpath("//div[@class='q7ywiQ']//span[@role='button']");

    // 2. Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // Initializing a standard 10-second wait for page elements
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 3. Actions (Updated with waits to prevent "NoSuchElementException")

    public void closeLoginPopup() {
        try {
            // Wait up to 5 seconds for the 'X' button to appear
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement closeBtn = shortWait.until(ExpectedConditions.elementToBeClickable(closePopupButton));
            closeBtn.click();
            System.out.println("Login popup closed successfully.");
        } catch (Exception e) {
            System.out.println("Login popup did not appear or was already closed.");
        }
    }

    public void clickLoginLink() {
        // Wait for the login button in the header to be clickable
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        loginBtn.click();
    }

    public void enterMobileNumber(String mobileNumber) {
        // Wait specifically for your input field to become visible before typing
        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileNumberInput));
        phoneInput.sendKeys(mobileNumber);
    }

    public void clickRequestOtp() {
        // Wait for the OTP button to be clickable
        WebElement otpBtn = wait.until(ExpectedConditions.elementToBeClickable(requestOtpButton));
        otpBtn.click();
    }

    public boolean isOtpScreenVisible() {
        try {
            // Wait for the success text to appear
            return wait.until(ExpectedConditions.visibilityOfElementLocated(otpScreenHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}