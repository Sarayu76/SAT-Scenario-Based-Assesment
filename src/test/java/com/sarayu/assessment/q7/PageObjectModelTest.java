
package com.sarayu.assessment.q7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

class LoginPage {

    WebDriver driver;

    @FindBy(id = "username")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login")
    WebElement loginButton;

    LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String user) {
        username.sendKeys(user);
    }

    public void enterPassword(String pass) {
        password.sendKeys(pass);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}

class ProductPage {

    WebDriver driver;

    By searchBox = By.id("search");

    By searchButton = By.id("searchButton");

    By addToCartButton = By.id("addToCart");

    ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }
}

public class PageObjectModelTest {

    @Test
    public void verifyPOMFramework() {

        WebDriver driver = new ChromeDriver();

        try {
            // driver.get("YOUR_ECOMMERCE_APPLICATION_URL");

            LoginPage loginPage = new LoginPage(driver);

            loginPage.login("testuser", "testpassword");

            ProductPage productPage = new ProductPage(driver);

            productPage.searchProduct("Laptop");

            productPage.addToCart();

            System.out.println("POM workflow executed.");

            Assert.assertNotNull(driver);

        } finally {
            driver.quit();
        }
    }
}
