package org.AdvancedSelenium.login;

import org.AdvancedSelenium.create_browser.RunBrowser;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class SuccessfulLogin extends RunBrowser {

    @Parameters({"username", "password", "expectedMessage"})
    @Test(priority = 2, enabled = true,dataProvider = "testDataDriven")
    public void login_test(String username, String password, String expectedErrorMessage) {
        //2-open test page
        String url = "https://the-internet.herokuapp.com/login";
        driver.get(url);

        //3-enter username
        WebElement user = driver.findElement(By.id("username"));
        user.sendKeys(username);

        //4-enter password
        WebElement pass = driver.findElement(By.name("password"));
        pass.sendKeys(password);

        //5-click login button
        WebElement logInButton = driver.findElement(By.tagName("button"));
        logInButton.click();
//        sleep(10000);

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

    @DataProvider(name = "testDataDriven")
    public Object[][] testData() {
        return new Object[][] {
                {"tomsmith", "SuperSecretPassword!", "You logged into a secure area!"},
        };
    }

}
