package org.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class SeleniumServerTest {


    @Test(enabled = true)
    public void selenium_server_test() {
        //		1-Create driver
        WebDriver driver = new ChromeDriver();
//      WebDriver driver = new FirefoxDriver();

        driver.get("https://www.linkedin.com/home");

        WebElement username = driver.findElement(By.xpath("/html//input[@id='session_key']"));
        username.sendKeys("mohammad.ali.shikhi.55@gmail.com");

        WebElement password = driver.findElement(By.cssSelector("input#session_password"));
        password.sendKeys("Mohammad.55@");
        sleep(5000);
        WebElement logInButton = driver.findElement(By.cssSelector(".btn-md.btn-primary.cursor-pointer.flex-shrink-0.sign-in-form__submit-btn--full-width"));
        logInButton.click();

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
