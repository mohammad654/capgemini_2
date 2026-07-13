
*** Settings ***
Documentation   This is a test suite for login page
Library    SeleniumLibrary

*** Variables ***
${URL}                https://rahulshettyacademy.com/loginpagePractise/
${BROWSER}            Chrome
${USERNAME}           Mohammad Ali
${PASSWORD}           mypassword
${error_message}      Incorrect username/password.
${valid_message}      Incorrect username/password.
${error_message_CSS}  css:.alert-danger

*** Test Cases ***
Valid Login Should failed with wrong password
    Open Browser    ${URL}    ${BROWSER}
    Input Text      id:username    ${USERNAME}
    Input Text      id:password    ${PASSWORD}
    Click Button    id:signInBtn
 

wait until it checks and display error message
     Wait Until Element Is Visible  css:.alert-danger
    
verify the error message is displayed    
    ${result} =    Get Text   ${error_message_CSS}
    Should Be Equal As Strings    ${result}    ${valid_message}
    Element Text Should Not Be    ${error_message_CSS}    Invalid username/password
    
Test Teardown     Close Browser

# robot "test_start.robot"