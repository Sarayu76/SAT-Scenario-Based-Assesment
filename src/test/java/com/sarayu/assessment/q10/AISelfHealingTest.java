
package com.sarayu.assessment.q10;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AISelfHealingTest {

    WebDriver driver;

    public WebElement findElementWithFallback(
        List<By> locators
    ) {

        for (By locator : locators) {

            List<WebElement> elements =
                driver.findElements(locator);

            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

                System.out.println(
                    "Element found using: " + locator
                );

                return elements.get(0);
            }
        }

        throw new RuntimeException(
            "Element not found using available locators."
        );
    }

    @Test
    public void testSelfHealingLocator() {

        driver = new ChromeDriver();

        try {

            // driver.get("YOUR_ECOMMERCE_APPLICATION_URL");

            WebDriverWait wait =
                new WebDriverWait(
                    driver,
                    Duration.ofSeconds(15)
                );

            // Primary and alternative locators.
            List<By> loginLocators = Arrays.asList(
                By.id("loginButton"),
                By.name("login"),
                By.cssSelector("button[data-testid='login']"),
                By.xpath("//button[contains(text(),'Login')]")
            );

            WebElement loginButton =
                wait.until(
                    ExpectedConditions.visibilityOf(
                        findElementWithFallback(loginLocators)
                    )
                );

            Assert.assertTrue(loginButton.isDisplayed());

            loginButton.click();

            System.out.println(
                "Login button identified using fallback locator."
            );

        } finally {

            if (driver != null) {
                driver.quit();
            }
        }
    }

    // AI integration concepts:
    // 1. AI-assisted test case generation.
    // 2. Self-healing locator identification.
    // 3. Intelligent waits based on application behavior.
    // 4. Failure analysis using screenshots and logs.
    // 5. Test case prioritization based on risk.
    // 6. Test execution optimization.
}
