package org.example.internet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class FailedTest {

    @Parameters({"username", "password", "expectedMessage"})
    @Test
    public void login_failed_test(String username, String password, String expectedErrorMessage) {
        System.out.println("Selenium is Starting to test with \nusername = " + username + "\npassword = " + password + "\nexpectedErrorMessage = " + expectedErrorMessage);
        //		1-Create driver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //		2-open test page
        String url = "https://the-internet.herokuapp.com/login";
        driver.get(url);
        System.out.println("Page is opened!!");
        //      3-enter username
        WebElement username_element = driver.findElement(By.id("username"));
        username_element.sendKeys(username);
        //      4-enter password
        WebElement password_element = driver.findElement(By.name("password"));
        password_element.sendKeys(password);
        //		5-click login button
        WebElement logInButton = driver.findElement(By.tagName("button"));
        logInButton.click();
        sleep(1000);
        //		6-Verifications
        WebElement errorMessage = driver.findElement(By.id("flash"));
        String actualErrorMessage = errorMessage.getText();
        //		7-successful login message
        Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage), "Actual error message does not contain expected. \nActual: " + actualErrorMessage + "\nExpected: " + expectedErrorMessage);

        driver.quit();
        System.out.println("Selenium is finished testing");
    }
    private void sleep(long m) {
        try {
            Thread.sleep(m);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
