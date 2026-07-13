package org.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class MainTest {

    private WebDriver driver;
    @Test
    public void table_test() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///Users/me/dev/workspace/WebDriverDemo/src/main/webapp/TableTest.html");

        //WebElement outerTable = driver.findElement(By.tagName("table"));
        //WebElement innerTable = outerTable.findElement(By.tagName("table"));
        //WebElement row = innerTable.findElements(By.tagName("td")).get(1);

        WebElement row = driver.findElement(By.xpath("/html/body/table/tbody/tr/td[2]/table/tbody/tr[2]/td"));
        System.out.println(row.getText());
    }

    @Test(enabled = false)
    public void select_item_test() {
        driver = new ChromeDriver();
        driver.get("C:\\Capgemini\\Test\\SeleniumPluralsightWebDriver_4_Java\\src\\main\\webapp\\SelectItemTest.html");
        WebElement selectElement = driver.findElement(By.id("select1"));
        Select select = new Select(selectElement);
        select.selectByVisibleText("Maybe");
        getQuit();
    }

    @Test(enabled = false)
    public void checkbox_test() {
        driver = new ChromeDriver();
        driver.get("C:\\Capgemini\\Test\\SeleniumPluralsightWebDriver_4_Java\\src\\main\\webapp\\CheckboxTest.html");
        WebElement checkbox = driver.findElement(By.id("lettuceCheckbox"));
        checkbox.click();
        System.out.println(checkbox.getAttribute("value"));
    }

    @Test(enabled = false)
    public void radio_button_Test() {

        driver = new ChromeDriver();
        driver.get("C:\\Capgemini\\Test\\SeleniumPluralsightWebDriver_4_Java\\src\\main\\webapp\\RadioButtonTest.html");

        List<WebElement> radio_buttons = driver.findElements(By.name("color"));
        radio_buttons.get(1).click();

        for (WebElement radioButton : radio_buttons) {
            if (radioButton.isSelected()) System.out.println(radioButton.getAttribute("value"));
        }
//
        // Quit the WebDriver instance
        getQuit();
    }

    private void getQuit() {
        driver.quit();
    }

//    @Parameters({"username", "password", "expectedMessage"})
//    @Test
//    public void login_test() throws InterruptedException {
//        //  URL    https://the-internet.herokuapp.com/login
//
//        System.out.println("Selenium is Starting to test loginTest");
//        //		1-Create driver
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        driver.get("https://the-internet.herokuapp.com/login");
//
//        WebElement username = driver.findElement(By.id("username"));
//        username.sendKeys("tomsmith");
//
//        WebElement password = driver.findElement(By.name("password"));
//        password.sendKeys("SuperSecretPassword!");
//
//
//        WebElement logInButton = driver.findElement(By.tagName("button"));
//        logInButton.click();
//
//        String expectedUrl = "https://the-internet.herokuapp.com/secure";
//        String actualUrl = driver.getCurrentUrl();
//        System.out.println("Expected URL: " + expectedUrl);
//        System.out.println("Actual URL: " + actualUrl);
//        Assert.assertEquals(actualUrl, expectedUrl, "Actual page URL is not the same as expected");
//
//
//        WebElement logOutButton = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
//        Assert.assertTrue(logOutButton.isDisplayed(), "Log Out button is not visible");
//
//        WebElement successMessage = driver.findElement(By.cssSelector("#flash"));
//        String expectedMessage = "You logged into a secure area!";
//        String actualMessage = successMessage.getText();
//
//        Assert.assertTrue(actualMessage.contains(expectedMessage),
//                "Actual message does not contain expected message.\nActual Message: " + actualMessage
//                        + "\nExpected Message: " + expectedMessage);
//
//
//
//        driver.quit();
//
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