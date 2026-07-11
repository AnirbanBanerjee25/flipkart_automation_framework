package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // 1. Locators
    private By searchBox = By.xpath("//div[@class='Afujtw']/input[@name='q' and @class='nw1UBF v1zwn25'] ");
    // Flipkart products are usually anchor tags that open in a blank target
    private By firstProduct = By.xpath("//a[@class='k7wcnx']");

    // 2. Constructor
    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 3. Actions
    public void enterSearchTermAndSubmit(String product) {
        // Wait for the search box to be visible, clear it just in case, type, and hit ENTER
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
        searchInput.sendKeys(product);
        searchInput.sendKeys(Keys.ENTER);
    }

    public boolean areSearchResultsDisplayed(String product) {
        try {
            // "(?i)" tells Selenium to ignore uppercase/lowercase differences
            // ".*" means there can be any characters before or after your search term
            return wait.until(ExpectedConditions.urlMatches("(?i).*q=" + product + ".*"));
        } catch (Exception e) {
            // This prints the exact URL to your console so you can see exactly why it failed!
            System.out.println("Assertion Failed! The URL Selenium got stuck on was: " + driver.getCurrentUrl());
            return false;
        }
    }
    public void clickFirstProduct() {
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
        product.click();
    }
}