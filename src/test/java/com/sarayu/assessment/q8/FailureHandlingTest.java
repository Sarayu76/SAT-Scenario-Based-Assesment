
package com.sarayu.assessment.q8;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(FailureListener.class)
public class FailureHandlingTest {

    public static WebDriver driver;

    @Test
    public void sampleTest() {

        driver = new ChromeDriver();

        // driver.get("YOUR_APPLICATION_URL");

        System.out.println("Test execution started.");

        // Add actual test steps here.
    }
}

class FailureListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver = FailureHandlingTest.driver;

        if (driver != null) {

            String timestamp =
                new SimpleDateFormat("yyyyMMdd_HHmmss")
                    .format(new Date());

            String fileName =
                "screenshots/" + result.getName()
                + "_" + timestamp + ".png";

            new File("screenshots").mkdirs();

            File source =
                ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            try {
                java.nio.file.Files.copy(
                    source.toPath(),
                    new File(fileName).toPath()
                );

                System.out.println(
                    "Screenshot saved: " + fileName
                );

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            System.out.println(
                "Failure reason: " + result.getThrowable()
            );

            driver.quit();
            FailureHandlingTest.driver = null;
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println(
            "Test passed: " + result.getName()
        );

        if (FailureHandlingTest.driver != null) {
            FailureHandlingTest.driver.quit();
            FailureHandlingTest.driver = null;
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test started: " + result.getName());
    }
}
