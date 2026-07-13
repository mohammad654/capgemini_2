import time

import pytest
from selenium.webdriver.common.by import By


class TestNegativeScenarios:
    @pytest.mark.login
    @pytest.mark.login_failed
    def test_negative_username(self, driver):
        # Open page
        driver.get("https://practicetestautomation.com/practice-test-login/")

        # Type username incorrectUser into Username field
        username_locator = driver.find_element(By.ID, "username")
        username_locator.send_keys("incorrectUser")

        # Type password Password123 into Password field
        password_locator = driver.find_element(By.NAME, "password")
        password_locator.send_keys("Password123")

        # Push Submit button
        submit_button_locator = driver.find_element(By.XPATH, "//button[@class='btn']")
        submit_button_locator.click()
        time.sleep(2)

        # Verify error message is displayed
        error_message_locator = driver.find_element(By.ID, "error")
        assert error_message_locator.is_displayed(), "Error message is not displayed, but it should be"

        # Verify error message text is Your username is invalid!
        error_message = error_message_locator.text
        assert error_message == "Your username is invalid!", "Error message is not expected"

    @pytest.mark.login
    @pytest.mark.login_failed
    def test_negative_password(self, driver):
        # Open page
        driver.get("https://practicetestautomation.com/practice-test-login/")

        # Type username student into Username field
        username_locator = driver.find_element(By.ID, "username")
        username_locator.send_keys("student")

        # Type password incorrectPassword into Password field
        password_locator = driver.find_element(By.NAME, "password")
        password_locator.send_keys("incorrectPassword")

        # Push Submit button
        submit_button_locator = driver.find_element(By.XPATH, "//button[@class='btn']")
        submit_button_locator.click()
        time.sleep(2)

        # Verify error message is displayed
        error_message_locator = driver.find_element(By.ID, "error")
        assert error_message_locator.is_displayed(), "Error message is not displayed, but it should be"

        # Verify error message text is Your password is invalid!
        error_message = error_message_locator.text
        assert error_message == "Your password is invalid!", "Error message is not expected"





# ---------------


# # Open browser
# # selenium 4
# import time
# import pytest
# from selenium import webdriver
# from selenium.webdriver.chrome.service import Service
# from selenium.webdriver.common.by import By
# from webdriver_manager.chrome import ChromeDriverManager



# @pytest.fixture()
# def driver():
#     print("Creating chrome driver")
#     my_driver = webdriver.Chrome(service=Service(ChromeDriverManager().install()))
#     yield my_driver
#     print("Closing chrome driver")
#     my_driver.quit()

# class  FailedLogin:
# # suite
#     # @pytest.mark.login
#     # @pytest.mark.login_failed
#     def login_failed_username(self,driver):
#      # Open page
#         driver.get("https://practicetestautomation.com/practice-test-login/")

#         # Type username incorrectUser into Username field
#         username_locator = driver.find_element(By.ID, "username")
#         username_locator.send_keys("incorrectUser")

#         # Type password Password123 into Password field
#         password_locator = driver.find_element(By.NAME, "password")
#         password_locator.send_keys("Password123")

#         # Push Submit button
#         submit_button_locator = driver.find_element(By.XPATH, "//button[@class='btn']")
#         submit_button_locator.click()
#         time.sleep(2)

#         # Verify error message is displayed
#         error_message_locator = driver.find_element(By.ID, "error")
#         assert error_message_locator.is_displayed(), "Error message is not displayed, but it should be"

#         # Verify error message text is Your username is invalid!
#         error_message = error_message_locator.text
#         assert error_message == "Your username is invalid!", "Error message is not expected"

#     def login_failed_password(self,driver):
#         # Open page
#         driver.get("https://practicetestautomation.com/practice-test-login/")

#         # Type username student into Username field
#         username_locator = driver.find_element(By.ID, "username")
#         username_locator.send_keys("student")

#         # Type password incorrectPassword into Password field
#         password_locator = driver.find_element(By.NAME, "password")
#         password_locator.send_keys("incorrectPassword")

#         # Push Submit button
#         submit_button_locator = driver.find_element(By.XPATH, "//button[@class='btn']")
#         submit_button_locator.click()
#         time.sleep(2)

#         # Verify error message is displayed
#         error_message_locator = driver.find_element(By.ID, "error")
#         assert error_message_locator.is_displayed(), "Error message is not displayed, but it should be"

#         # Verify error message text is Your password is invalid!
#         error_message = error_message_locator.text
#         assert error_message == "Your password is invalid!", "Error message is not expected"


# # Create an instance of the SeleniumServerTest class
# selenium_test = FailedLogin()
# # Call the selenium_server_test method
# selenium_test.login_failed_username()
# selenium_test.login_failed_password()

        # pytest failed_login.py 