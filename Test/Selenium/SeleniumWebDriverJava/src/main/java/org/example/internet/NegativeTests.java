package org.example.internet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class NegativeTests {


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
//    @Test(priority = 1)
//    public void incorrectUsernameTest() {
//        System.out.println("Selenium is Starting to test loginTest");
//        //		1-Create driver
//        WebDriver driver = new ChromeDriver();
//        // maximize browser window
//        driver.manage().window().maximize();
//
//        //		2-open test page
//        String url = "https://the-internet.herokuapp.com/login";
//        driver.get(url);
//        driver.manage().window().maximize();
//        System.out.println("Page is opened.");
////		enter username
//        WebElement username = driver.findElement(By.id("username"));
//        username.sendKeys("incorrectUsername");
////		enter password
//        WebElement password = driver.findElement(By.name("password"));
//        password.sendKeys("SuperSecretPassword!");
////		click login button
//        WebElement logInButton = driver.findElement(By.tagName("button"));
//        logInButton.click();
//
//        sleep(3000);
//
//        // Verifications
//        WebElement errorMessage = driver.findElement(By.id("flash"));
//        String expectedErrorMessage = "Your username is invalid!";
//        String actualErrorMessage = errorMessage.getText();
//
//        Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage),
//                "Actual error message does not contain expected. \nActual: "
//                        + actualErrorMessage + "\nExpected: "
//                        + expectedErrorMessage);
//
//        // Close browser
//        driver.quit();
//        System.out.println("Selenium is finished loginTest test");
//    }

    //    @Test(priority = 2,enabled = true)
//    public void incorrectPasswordTest() {
//        System.out.println("Starting incorrectPasswordTest");
//
////		Create driver
////        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
//        WebDriver driver = new ChromeDriver();
//
//        // sleep for 3 seconds
//        sleep(3000);
//
//        // maximize browser window
//        driver.manage().window().maximize();
//
////		open test page
//        String url = "http://the-internet.herokuapp.com/login";
//        driver.get(url);
//        System.out.println("Page is opened.");
//
////		enter username
//        WebElement username = driver.findElement(By.id("username"));
//        username.sendKeys("tomsmith");
//
//
////		enter password
//        WebElement password = driver.findElement(By.name("password"));
//        password.sendKeys("incorrectPassword!");
//
////		click login button
//        WebElement logInButton = driver.findElement(By.tagName("button"));
//        logInButton.click();
//
//        sleep(3000);
//
//        // Verifications
//        WebElement errorMessage = driver.findElement(By.id("flash"));
//        String expectedErrorMessage = "Your password is invalid!";
//        String actualErrorMessage = errorMessage.getText();
//
//        Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage),
//                "Actual error message does not contain expected. \nActual: "
//                        + actualErrorMessage + "\nExpected: "
//                        + expectedErrorMessage);
//
//        // Close browser
//        driver.quit();
//    }
    private void sleep(long m) {
        try {
            Thread.sleep(m);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
