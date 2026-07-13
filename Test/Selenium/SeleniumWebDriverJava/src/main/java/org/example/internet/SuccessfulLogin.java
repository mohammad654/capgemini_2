package org.example.internet;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;


public class SuccessfulLogin {
    private WebDriver driver;

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    private void setUp(@Optional("chrome") String browser) {
        System.out.println("Selenium is Starting to test loginTest");
        //		1-Create driver
        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
//                sleep(5000);

                break;
            case "firefox":
//                System.setProperty("webdriver.gecko.driver", "src/main/resources/geckodriver.exe");
                driver = new FirefoxDriver();
//                driver = new ChromeDriver();
                break;
            default:
                driver = new ChromeDriver();
                break;
        }

//        sleep(8000);

        // Move browser window to the left monitor
        driver.manage().window().setPosition(new Point(-1000,200));
        driver.manage().window().maximize();
    }

    @Parameters({"username", "password", "expectedMessage"})
    @Test(priority = 2,enabled = true)
    public void login_test(String username, String password, String expectedErrorMessage) {
        //2-open test page
        String url = "https://the-internet.herokuapp.com/login";
        driver.get(url);

        //3-enter username
        WebElement user = driver.findElement(By.id("username"));
        user.sendKeys(username);
        sleep(3000);

        //4-enter password
        WebElement pass = driver.findElement(By.name("password"));
        pass.sendKeys(password);
        sleep(3000);

        //5-click login button
        WebElement logInButton = driver.findElement(By.tagName("button"));
        logInButton.click();
        sleep(2000);

        //6-verification:
        //7-new url
        String expectedUrl = "https://the-internet.herokuapp.com/secure";
        String actualUrl = driver.getCurrentUrl();
        System.out.println("Expected URL: " + expectedUrl);
        System.out.println("Actual URL: " + actualUrl);
        Assert.assertEquals(actualUrl, expectedUrl, "Actual page URL is not the same as expected");

        //8-logout button is visible
        WebElement logOutButton = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
        Assert.assertTrue(logOutButton.isDisplayed(), "Log Out button is not visible");

        //9-successful login message
        WebElement successMessage = driver.findElement(By.cssSelector("#flash"));
        String actualMessage = successMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedErrorMessage), "Actual message does not contain expected message.\nActual Message: " + actualMessage + "\nExpected Message: " + expectedErrorMessage);

        // tearDown();
    }


    @Parameters({"username", "password", "expectedMessage"})
    @Test(priority = 1,enabled = false)
    public void login_failed_test(String username, String password, String expectedErrorMessage) {

        String url = "https://the-internet.herokuapp.com/login";
        driver.get(url);

        WebElement username_element = driver.findElement(By.id("username"));
        username_element.sendKeys(username);

        WebElement password_element = driver.findElement(By.name("password"));
        password_element.sendKeys(password);

        WebElement logInButton = driver.findElement(By.tagName("button"));
        logInButton.click();
        sleep(1000);

        WebElement errorMessage = driver.findElement(By.id("flash"));
        String actualErrorMessage = errorMessage.getText();

        Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage), "Actual error message does not contain expected. \nActual: " + actualErrorMessage + "\nExpected: " + expectedErrorMessage);
    }
    @AfterMethod(alwaysRun = true)
    private void tearDown() {
        // Close browser
        driver.quit();
        System.out.println("Selenium is finished loginTest test");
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

//mvn compile
//mvn clean test
//mvn -Dtest=PositiveTests clean test
