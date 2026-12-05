
package com.sarayu.assessment.q1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLocatorTest {

    @Test
    public void testDynamicLocator() {

        WebDriver driver = new ChromeDriver();

        try {
            // Locate Login button using dynamic XPath
            WebElement loginButton = driver.findElement(
                By.xpath("//button[starts-with(@id,'login_btn_')]")
            );

            // Verify button is displayed
            Assert.assertTrue(loginButton.isDisplayed());

            // Click Login button
            loginButton.click();

            System.out.println("Login button clicked successfully");

        } finally {
            driver.quit();
        }
    }
}
