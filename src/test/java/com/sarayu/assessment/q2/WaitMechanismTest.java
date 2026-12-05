
package com.sarayu.assessment.q2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WaitMechanismTest {

    @Test
    public void verifyAccountBalance() {

        WebDriver driver = new ChromeDriver();

        try {
            // Wait for the account balance after login
            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
            );

            // Example: application page is already loaded
            WebElement loginButton = driver.findElement(
                By.id("loginButton")
            );

            loginButton.click();

            // Wait until account balance becomes visible
            WebElement accountBalance = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("accountBalance")
                )
            );

            // Validate account balance
            Assert.assertTrue(accountBalance.isDisplayed());

            System.out.println(
                "Account Balance: " + accountBalance.getText()
            );

        } finally {
            driver.quit();
        }
    }
}
