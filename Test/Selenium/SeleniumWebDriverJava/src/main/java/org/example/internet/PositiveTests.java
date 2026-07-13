package org.example.internet;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PositiveTests {
    @Test
    public void login_test() throws InterruptedException {
        //  URL    https://the-internet.herokuapp.com/login

        System.out.println("Selenium is Starting to test loginTest");
        //		1-Create driver
        //  old version  System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
       // sleep(2000);

        //		2-open test page
        String url = "https://the-internet.herokuapp.com/login";
        driver.get(url);
        driver.manage().window().maximize();
        System.out.println("Page is opened.");
       // sleep(2000);

        //		3-enter username
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("tomsmith");
      //  sleep(1000);

        //		4-enter password
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("SuperSecretPassword!");
      //  sleep(3000);

        //		5-click login button
        WebElement logInButton = driver.findElement(By.tagName("button"));
        logInButton.click();
      //  sleep(5000);

        //		6-verification:
        //		7-new url
        String expectedUrl = "https://the-internet.herokuapp.com/secure";
        String actualUrl = driver.getCurrentUrl();
        System.out.println("Expected URL: " + expectedUrl);
        System.out.println("Actual URL: " + actualUrl);
        Assert.assertEquals(actualUrl, expectedUrl, "Actual page URL is not the same as expected");

        //		8-logout button is visible
        WebElement logOutButton = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
        Assert.assertTrue(logOutButton.isDisplayed(), "Log Out button is not visible");
        //		9-successful login message
        WebElement successMessage = driver.findElement(By.cssSelector("#flash"));
        String expectedMessage = "You logged into a secure area!";
        String actualMessage = successMessage.getText();
//         Assert.assertEquals(actualMessage, expectedMessage, "Actual message is not the same as expected");
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Actual message does not contain expected message.\nActual Message: " + actualMessage
                        + "\nExpected Message: " + expectedMessage);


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
