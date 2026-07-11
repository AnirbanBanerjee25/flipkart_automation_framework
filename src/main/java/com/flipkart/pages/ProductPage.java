package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Set;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // 1. Locators
    private By addToCartButton = By.xpath("//div[text()='Buy now']");

    // UPDATED: Locator to detect the Login Prompt (looking for the text input box or login header)
    private By loginPromptInput = By.xpath("//div[text()='Log in to complete your shopping']");

    // 2. Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 3. Actions
    public void switchToNewTab() {
        String originalWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public void clickAddToCart() {
        int attempts = 0;
        // Try up to 3 times to handle potential dynamic re-renders
        while (attempts < 3) {
            try {
                // Fetch a fresh reference to the element right before clicking
                WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
                cartBtn.click();
                System.out.println("Successfully clicked the Add to Cart button.");
                break; // Break out of the loop if the click succeeds
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Element went stale because the DOM re-rendered. Retrying click... Attempt " + (attempts + 1));
            }
            attempts++;
        }
    }

    // UPDATED: Replaced the cart verification with Login Prompt verification
    public boolean isLoginPromptDisplayed() {
        try {
            // Wait for the login screen to appear after clicking Add to Cart
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginPromptInput)).isDisplayed();
        } catch (Exception e) {
            System.out.println("Login prompt did not appear. Current URL: " + driver.getCurrentUrl());
            return false;
        }
    }
}