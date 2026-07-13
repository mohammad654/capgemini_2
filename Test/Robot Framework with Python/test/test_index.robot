
*** Settings ***
Documentation   This is a test suite for login page
Library    SeleniumLibrary
Resource   resource.robot
# Parameterized

# Test Template    Parameterized with multiple data set login
*** Variables ***

*** Keywords ***

*** Test Cases ***
Login Should failed with wrong password
    Open Browser with Arguments  ${url}    ${browser}
    Maximize Browser Window
    Fill the login form with invalid password    ${user_name}    ${invalid_password}
    Click Button with Arguments     ${log_in_button}
    Wait until it checks and display error message   ${error_message}
    verify the error message is displayed   ${error_message}
    Close the browser session

Login Should pass with correct password
    Open Browser with Arguments  ${url}    ${browser}
    Maximize Browser Window
    fill the login form with valid password    ${user_name}    ${valid_password}
    Click Button with Arguments    ${log_in_button}
    Wait until it checkout is Visible   ${check_out}
    Verify Card Titles In The Shop Page     
    Select the product and add to cart  Samsung Note 8
    Close the browser session

Select form checkbox and navigate to child window 
    Open Browser with Arguments  ${url}    ${browser}
    Maximize Browser Window
    Fill the login form with valid password    ${user_name}    ${valid_password}
    Select the user option checkbox     user
    Select form dropdown list by value 
    Select check_box terms and condition
    Click Button with Arguments    ${log_in_button}
    Close the browser session

Validate new window browser funcnationalty
    Open Browser with Arguments  ${url}    ${browser}
    Click on the link to open new window
    Switch to new window
    Grab the Email id from the new window
    Switch back to the main window
    Click Button with Arguments    ${log_in_button}
    Close the browser session


# Test Teardown    Close the browser session 
# robot "test_index.robot"