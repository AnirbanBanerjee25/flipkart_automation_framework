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

    private By brandHeader = By.xpath("//div[@class='iCspr8 AF1m2F']/div[text()='Brand']"); // The accordion header
    private By brandSearchInput = By.xpath("//input[@placeholder='Search Brand']");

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


    public void selectBrand(String brandName) {
        // 1. Click the "BRAND" header to expand it
        driver.findElement(brandHeader).click();
        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // 2. Enter the brand name in the search box
        WebElement searchBox = driver.findElement(brandSearchInput);
        searchBox.clear();
        searchBox.sendKeys(brandName);

        // 3. Small wait to let the dynamic list filter itself
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        // 4. Find the checkbox matching that specific brand and click it
        //driver.findElement(By.xpath("//div[@title='SONY']//div[@class='ybaCDx']")).click();
        // Dynamically insert the brandName variable into the XPath
        driver.findElement(By.xpath("//div[@title='" + brandName.toUpperCase() + "']//div[@class='ybaCDx']")).click();

        // 5. Wait for the page to refresh results
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }
    public void sortBy(String option) {
        // Locate the sort button by its text (e.g., "Price -- Low to High")
        By sortOption = By.xpath("//div[text()='" + option + "']");

        // Wait for it to be clickable and click
        wait.until(ExpectedConditions.elementToBeClickable(sortOption)).click();

        // Give the page 2 seconds to refresh results after clicking sort
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }
    public java.util.List<Integer> getDisplayedPrices() {
        // Updated with your correct locator
        java.util.List<WebElement> priceElements = driver.findElements(By.xpath("//div[@class='hZ3P6w']"));
        java.util.List<Integer> prices = new java.util.ArrayList<>();

        for (WebElement element : priceElements) {
            String priceText = element.getText().replaceAll("[^0-9]", ""); // Keep only numbers
            if (!priceText.isEmpty()) {
                prices.add(Integer.parseInt(priceText));
            }
        }
        return prices;
    }
}