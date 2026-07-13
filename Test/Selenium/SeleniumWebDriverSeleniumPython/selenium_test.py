
import time

from selenium import webdriver
from selenium.webdriver.chrome.service import Service as ChromeService
from webdriver_manager.chrome import ChromeDriverManager
from selenium.webdriver.common.by import By

class SeleniumServerTest:

    def selenium_server_test(self):
        # Configure Chrome options
        chrome_options = webdriver.ChromeOptions()
        # Uncomment the line below if you want to run Chrome in headless mode
        # chrome_options.add_argument("--headless")
        
        # Initialize Chrome driver
        driver = webdriver.Chrome(options=chrome_options)
        
        # Navigate to the LinkedIn homepage
        driver.get("https://www.linkedin.com/home")
        time.sleep(5)
        
        # Find the username input field and enter the username
        username = driver.find_element(By.XPATH, "/html//input[@id='session_key']")
        username.send_keys("mohammad.ali.shikhi.55@gmail.com")
        time.sleep(10)
        
        # Find the password input field and enter the password
        password = driver.find_element(By.CSS_SELECTOR, "input#session_password")
        password.send_keys("adkfjhf")
        time.sleep(5)
        
        # Find and click the login button
        logInButton = driver.find_element(By.CSS_SELECTOR, ".btn-md.btn-primary.cursor-pointer.flex-shrink-0.sign-in-form__submit-btn--full-width")
        logInButton.click()

        # Close the driver
        driver.quit()

# # Create an instance of the SeleniumServerTest class
# selenium_test = SeleniumServerTest()
# # Call the selenium_server_test method
# selenium_test.selenium_server_test()