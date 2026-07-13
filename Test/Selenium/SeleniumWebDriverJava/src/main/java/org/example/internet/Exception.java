package org.example.internet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.Point;

import java.time.Duration;

public class Exception {
	private WebDriver driver;
	@Test
	public void no_such_element_exception() throws InterruptedException {

		System.out.println("Selenium is Starting to test loginTest");
		driver = new ChromeDriver();
		driver.manage().window().setPosition(new Point(-1000,200));
		driver.manage().window().maximize();

//		Open page
		driver.get("https://practicetestautomation.com/practice-test-exceptions/");

//		Click Add button
		WebElement add_button = driver.findElement(By.id("add_btn"));
		add_button.click();
//		Implicit waits
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//		Verify Row 2 input field is displayed
		// Explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement row_input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row2']/input")));

		quit();
	}

	@Test
	public void element_not_interact_exception() {

		System.out.println("Selenium is Starting to test loginTest");
		driver = new ChromeDriver();
		driver.manage().window().setPosition(new Point(-1000,200));
		driver.manage().window().maximize();

		driver.get("https://practicetestautomation.com/practice-test-exceptions/");

		// Click Add button
		WebElement add_button = driver.findElement(By.id("add_btn"));
		add_button.click();

		// Wait for the second row to load
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement row_input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row2']/input")));

		// Type text into the second input field
		row_input.sendKeys("Sushi");

		// Push Save button using locator By.name(“Save”)
		WebElement save_button = driver.findElement(By.xpath("//div[@id='row2']/button[@name='Save']"));
		save_button.click();

		// Verify text saved
		WebElement confirmation_message = driver.findElement(By.id("confirmation"));
		String message_text = confirmation_message.getText();
		Assert.assertEquals(message_text, "Row 2 was saved", "Confirmation message text is not expected");
	}


	@Test
	public void invalid_element_state_exception( ) {
		System.out.println("Selenium is Starting to test loginTest");
		driver = new ChromeDriver();
		driver.manage().window().setPosition(new Point(-1000,200));
		driver.manage().window().maximize();

		driver.get("https://practicetestautomation.com/practice-test-exceptions/");

		// Clear input field
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement row1_input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row1']/input")));
		WebElement edit_button = driver.findElement(By.id("edit_btn"));
		edit_button.click();

		wait.until(ExpectedConditions.elementToBeClickable(row1_input));
		row1_input.clear();

		// Type text into the input field
		row1_input.sendKeys("Sushi");

		WebElement save_button = driver.findElement(By.id("save_btn"));
		save_button.click();

		// Verify text changed
		String value = row1_input.getAttribute("value");
		Assert.assertEquals(value, "Sushi", "Input 1 field value is not expected");

		// Verify text saved
		WebElement confirmation_message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
		String message_text = confirmation_message.getText();
		Assert.assertEquals(message_text, "Row 1 was saved", "Confirmation message text is not expected");
	}
	@Test
	public void staleElementReferenceExceptionTest( ) {
		System.out.println("Selenium is Starting to test loginTest");
		driver = new ChromeDriver();
		driver.manage().window().setPosition(new Point(-1000,200));
		driver.manage().window().maximize();

		// Open page
		driver.get("https://practicetestautomation.com/practice-test-exceptions/");

		// Push add button
		WebElement add_button_element = driver.findElement(By.id("add_btn"));
		add_button_element.click();

		// Verify instruction text element is no longer displayed
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("instructions"))), "Instructions are still displayed");
	}

	@Test
	public void timeoutExceptionTest( ) {
		// Test case 5: TimeoutException
		// Open page
		driver.get("https://practicetestautomation.com/practice-test-exceptions/");

		// Click Add button
		WebElement addButtonElement = driver.findElement(By.id("add_btn"));
		addButtonElement.click();

		// Wait for 3 seconds for the second input field to be displayed
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		WebElement row2Input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='row2']/input")));

		// Verify second input field is displayed
		Assert.assertTrue(row2Input.isDisplayed(), "Row 2 is not displayed");
	}
	@AfterMethod(alwaysRun = true)
	private void quit() {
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
