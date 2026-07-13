package org.AdvancedSelenium.login;

import org.AdvancedSelenium.create_browser.RunBrowser;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FailedLogin extends RunBrowser {


    @Parameters({"username", "password", "expectedMessage"})
    @Test(priority = 1,dataProvider = "testDataDriven")
    public void login_failed_test(String username, String password, String expectedErrorMessage) {
        System.out.println("Starting negativeTest");

        // open main page
        String url = "http://the-internet.herokuapp.com/";
        driver.get(url);
        System.out.println("Main page is opened.");

        // Click on Form Authentication link
        driver.findElement(By.linkText("Form Authentication")).click();

        // enter username and password
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);

        // push log in button
        driver.findElement(By.className("radius")).click();

        // Verification
        String actualErrorMessage = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage), "actualErrorMessage does not contain expectedErrorMessage\nexpectedErrorMessage: " + expectedErrorMessage + "\nactualErrorMessage: " + actualErrorMessage);
    }
    @DataProvider(name = "testDataDriven")
    public Object[][] testData() {
        return new Object[][] {
                {"incorrectUsername", "SuperSecretPassword!", "Your username is invalid!"},
                {"tomsmith", "incorrectPassword!", "Your password is invalid!"},
        };
    }

}
