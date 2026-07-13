import time

import pytest
from selenium.webdriver.common.by import By


class TestLoginSuccessful:

    @pytest.mark.login
    @pytest.mark.login_successful_suite
    @pytest.mark.parametrize("username, password, expected_message",
                             [("student", "Password123", "Logged In Successfully")])
    def test_login_successful(self, driver,username,password,expected_message):
        # Go to webpage
        driver.get("https://practicetestautomation.com/practice-test-login/")
        # time.sleep(2)

        # Type username student into Username field
        username_locator = driver.find_element(By.ID, "username")
        username_locator.send_keys(username)

        # Type password Password123 into Password field
        password_locator = driver.find_element(By.NAME, "password")
        password_locator.send_keys(password)
        # driver.close()
        # driver.implicitly_wait(10)

        # Push Submit button
        submit_button_locator = driver.find_element(By.XPATH, "//button[@class='btn']")
        submit_button_locator.click()
        # time.sleep(2)

        # Verify new page URL contains practicetestautomation.com/logged-in-successfully/
        actual_url = driver.current_url
        assert actual_url == "https://practicetestautomation.com/logged-in-successfully/"

        # Verify new page contains expected text ('Congratulations' or 'successfully logged in')
        text_locator = driver.find_element(By.TAG_NAME, "h1")
        actual_text = text_locator.text
        assert actual_text == expected_message

        # Verify button Log out is displayed on the new page
        log_out_button_locator = driver.find_element(By.LINK_TEXT, "Log out")
        assert log_out_button_locator.is_displayed()

# # Create an instance of the SeleniumServerTest class
# selenium_test = LoginSuccessful()
# # Call the selenium_server_test method
# selenium_test.login_successful()

# pytest login_test.py 


