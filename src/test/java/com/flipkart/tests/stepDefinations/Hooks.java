package com.flipkart.tests.stepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class Hooks {

    // Declaring the driver as static allows your step definitions to easily access it
    public static WebDriver driver;

    @Before
    public void setup() {
        // 1. Setup ChromeDriver using WebDriverManager (from your pom.xml)
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Resolves websocket connection issues in newer Chrome versions
        options.addArguments("--remote-allow-origins=*");

        // 2. Initialize the driver
        driver = new ChromeDriver(options);

        // 3. Standard browser configurations
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void tearDown(Scenario scenario) {
        // 1. Check if the scenario failed
        if (scenario.isFailed()) {
            try {
                // 2. Take the screenshot as an array of bytes
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                // 3. Attach it to the Cucumber HTML report
                scenario.attach(screenshot, "image/png", "Failed_Screenshot");
                System.out.println("Screenshot attached to report for failed scenario: " + scenario.getName());
            } catch (Exception e) {
                System.out.println("Failed to capture screenshot: " + e.getMessage());
            }
        }

        // Close the browser completely after the scenario finishes
        if (driver != null) {
            driver.quit();
        }
    }
}