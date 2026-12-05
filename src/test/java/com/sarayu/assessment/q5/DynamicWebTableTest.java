
package com.sarayu.assessment.q5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicWebTableTest {

    @Test
    public void verifyTransactionTable() {

        WebDriver driver = new ChromeDriver();

        try {
            // Open the banking application when its URL is available.
            // driver.get("YOUR_BANKING_APPLICATION_URL");

            By rowsLocator = By.xpath("//table/tbody/tr");

            List<WebElement> rows =
                driver.findElements(rowsLocator);

            System.out.println("Total rows: " + rows.size());

            // Find transaction belonging to customer C102.
            WebElement customerRow = driver.findElement(
                By.xpath("//table/tbody/tr[td[normalize-space()='C102']]")
            );

            String customer =
                customerRow.findElement(By.xpath("./td[1]")).getText();

            String name =
                customerRow.findElement(By.xpath("./td[2]")).getText();

            String transactionId =
                customerRow.findElement(By.xpath("./td[3]")).getText();

            String amount =
                customerRow.findElement(By.xpath("./td[4]")).getText();

            String status =
                customerRow.findElement(By.xpath("./td[5]")).getText();

            System.out.println("Customer: " + customer);
            System.out.println("Name: " + name);
            System.out.println("Transaction ID: " + transactionId);
            System.out.println("Amount: " + amount);
            System.out.println("Status: " + status);

            Assert.assertEquals(customer, "C102");
            Assert.assertEquals(name, "Priya");
            Assert.assertEquals(amount, "3000");

            // Traverse all rows and columns.
            for (WebElement row : rows) {

                List<WebElement> columns =
                    row.findElements(By.tagName("td"));

                for (WebElement column : columns) {
                    System.out.print(column.getText() + " | ");
                }

                System.out.println();
            }

            // Validate successful transactions.
            boolean successFound = false;

            for (WebElement row : rows) {

                String rowStatus =
                    row.findElement(By.xpath("./td[5]")).getText();

                if (rowStatus.equalsIgnoreCase("Success")) {
                    successFound = true;
                    System.out.println("Successful transaction found.");
                }
            }

            Assert.assertTrue(successFound);

        } finally {
            driver.quit();
        }
    }
}
