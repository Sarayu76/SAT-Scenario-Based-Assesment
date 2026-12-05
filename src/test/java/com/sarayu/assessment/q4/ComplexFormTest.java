
package com.sarayu.assessment.q4;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ComplexFormTest {

    @Test
    public void completeAdmissionForm() {

        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

            // Open the admission application when its URL is available.
            // driver.get("YOUR_ADMISSION_APPLICATION_URL");

            driver.findElement(By.id("studentName"))
                  .sendKeys("Sarayu");

            // Select gender.
            driver.findElement(By.id("female")).click();

            // Select department from dropdown.
            WebElement departmentElement =
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("department")
                ));

            Select department = new Select(departmentElement);
            department.selectByVisibleText("Computer Science");

            // Wait for dynamically enabled checkboxes.
            WebElement javaCheckbox =
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("javaSkill")
                ));

            if (!javaCheckbox.isSelected()) {
                javaCheckbox.click();
            }

            WebElement seleniumCheckbox =
                wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("seleniumSkill")
                ));

            if (!seleniumCheckbox.isSelected()) {
                seleniumCheckbox.click();
            }

            // Upload certificate using the actual file path.
            driver.findElement(By.id("certificate"))
                  .sendKeys("C:\\YOUR_FOLDER\\certificate.pdf");

            // Submit form.
            driver.findElement(By.id("submit")).click();

            System.out.println("Admission form submitted.");

            // Replace with the actual success message locator.
            // Assert.assertTrue(driver.findElement(
            //     By.id("successMessage")).isDisplayed());

        } finally {
            driver.quit();
        }
    }
}
