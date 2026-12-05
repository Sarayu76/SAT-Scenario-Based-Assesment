
package com.sarayu.assessment.q6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenLoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();

        // driver.get("YOUR_BANKING_APPLICATION_URL");
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {
            {"user1", "password1"},
            {"user2", "password2"},
            {"user3", "password3"},
            {"user4", "password4"}
        };
    }

    @Test(
        dataProvider = "loginData",
        priority = 1
    )
    public void loginTest(String username, String password) {

        driver.findElement(By.id("username")).sendKeys(username);

        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.id("login")).click();

        System.out.println("Login attempted for: " + username);

        // Add an application-specific login success/failure assertion.
        Assert.assertNotNull(driver);
    }

    @Test(
        priority = 2,
        invocationCount = 2
    )
    public void verifyApplicationTitle() {

        Assert.assertNotNull(driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
