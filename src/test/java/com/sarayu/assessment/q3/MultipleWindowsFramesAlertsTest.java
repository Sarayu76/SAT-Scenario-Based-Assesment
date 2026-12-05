
package com.sarayu.assessment.q3;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultipleWindowsFramesAlertsTest {

    @Test
    public void handleWindowsFramesAndAlerts() {

        WebDriver driver = new ChromeDriver();

        try {
            // Open the insurance application when its URL is available.
            // driver.get("YOUR_INSURANCE_APPLICATION_URL");

            String parentWindow = driver.getWindowHandle();

            // Click Policy Details to open a new window.
            // driver.findElement(By.id("policyDetails")).click();

            Set<String> windows = driver.getWindowHandles();

            for (String window : windows) {
                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            // Switch to the customer details iframe.
            driver.switchTo().frame(
                driver.findElement(By.id("customerFrame"))
            );

            WebElement customerName =
                driver.findElement(By.id("customerName"));

            Assert.assertTrue(customerName.isDisplayed());

            System.out.println(
                "Customer: " + customerName.getText()
            );

            driver.switchTo().defaultContent();

            // Click Delete Policy when the actual page is available.
            // driver.findElement(By.id("deletePolicy")).click();

            // Handle JavaScript confirmation alert.
            Alert alert = driver.switchTo().alert();

            System.out.println("Alert: " + alert.getText());

            alert.accept();

        } finally {
            driver.quit();
        }
    }
}
