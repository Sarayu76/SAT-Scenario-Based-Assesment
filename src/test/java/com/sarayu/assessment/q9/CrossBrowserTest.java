
package com.sarayu.assessment.q9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {

    @Test
    @Parameters("browser")
    public void testCrossBrowser(
        @Optional("chrome") String browser
    ) {

        WebDriver driver = null;

        try {

            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            }

            else if (browser.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            }

            else if (browser.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            }

            else {
                throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
                );
            }

            // driver.get("YOUR_APPLICATION_URL");

            System.out.println(
                "Running test in: " + browser
            );

            Assert.assertNotNull(driver);

            // Add common application test steps here.

        } finally {

            if (driver != null) {
                driver.quit();
            }
        }
    }
}
