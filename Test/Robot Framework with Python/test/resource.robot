
*** Settings ***
Documentation   This is a test suite for login page
Library    SeleniumLibrary
Library    Collections
Library    String
Resource   resource.robot
# Test Teardown    Close Browser

*** Variables ***
${url}                https://rahulshettyacademy.com/loginpagePractise/
${browser}            Chrome
${user_name}            rahulshettyacademy
${invalid_password}   mypassword
${valid_password}     learning
${log_in_button}       id:signInBtn
${error_message}      Incorrect username/password.
${valid_message}      Incorrect username/password.
${error_message_CSS}  css:.alert-danger
${check_out}          css:.nav-link
${check_box}          css:input[value="user"]
${SKIP_TEST}    True
 
*** Keywords ***

Open Browser with Arguments
    [Arguments]    ${url}    ${browser}
    Create Webdriver    ${browser}
    Go To    ${url}

Maximize Browser Window du
    Maximize Browser Window

Fill the login form with invalid password
    [Arguments]    ${usernae}    ${invaled_passwrod}
    Input Text      id:username    ${user_name}
    Input Text      id:password    ${invalid_password}

wait until it checks and display error message
    [Arguments]    ${error_message}
    Wait Until Element Is Visible    ${error_message_CSS}

verify the error message is displayed 
    [Arguments]    ${error_message}
    ${result} =    Get Text   ${error_message_CSS}
    Should Be Equal As Strings    ${result}    ${valid_message}
    Element Text Should Not Be    ${error_message_CSS}    Invalid username/password

Fill the login form with valid password
    [Arguments]    ${usernae}    ${valed_passwrod}
    Input Text      id:username    ${user_name}
    Input Text      id:password    ${valid_password}

Click Button with Arguments
    [Arguments]    ${log_in_butto}
    Click Element    ${log_in_button}

Wait until it checkout is Visible
    [Arguments]    ${check_out}
    Wait Until Element Is Visible    ${check_out}

Verify Card Titles In The Shop Page
    @{expected_list}=     Create List     iphone X    Samsung Note 8    Nokia Edge    Blackberry
    ${elements}=    Get WebElements    css:.card-title
    @{actual_list}=    Create List
    
    FOR    ${element}    IN    @{elements}
        #  ${text}=    Get Text    ${element} instand of ${element.text}
        Log    ${element.text}
        Append To List    ${actual_list}    ${element.text}
        Run Keyword If    '${element.text}' in @{expected_list}    Log    ${element.text} is present in the list
        ...    ELSE    Fail    ${element.text} is not present in the list
    END
    Lists Should Be Equal    ${expected_list}    ${actual_list}

     # Verify all expected items are present
    FOR    ${expected_item}    IN    @{actual_list}
        Run Keyword If    '${expected_item}' in ${actual_list}    
        ...    Log    ${expected_item} is present in the list    
        ...    ELSE    Fail    ${expected_item} is not found in the list
    END
Select The Product And Add To Cart

    [Arguments]    ${product_name} 
    ${index}=    Set Variable    1

    ${elements}=    Get WebElements    css:.card-title  # fetches all web elements matching the CSS selector
    FOR    ${element}    IN    @{elements}
        ${text}=    Get Text    ${element}
        Exit For Loop If    '${product_name}' == '${text}'
        ${index}=    Evaluate    ${index} + 1
    END

    Click Element    xpath=(//*[@class='card-footer'])[${index}]/button

Select the user option checkbox
    [Arguments]    ${user_role}   
    Click Element   css:input[value=${user_role}] 
    Wait Until Element Is Visible    id:okayBtn
    Click Element    id:okayBtn
    Wait Until Element Is Not Visible    css:.modal-body

  

Select form dropdown list by value  
     Select From List By Value    css:select.form-control    teach
     Select From List By Value    css:select.form-control    consult

Select check_box terms and condition
    # Click Element    id:terms
    Select Checkbox    id:terms
    Checkbox Should Be Selected     id:terms


# ====================================================================================================
Click on the link to open new window
    Click Element    css:.blinkingText
    Sleep    5s

Switch to new window
    Switch Window    new
    Element Text Should Be    css:h1    DOCUMENTS REQUEST

Grab the Email id from the new window
    # Switch To Window    1
    ${paragraph}=    Get Text    css:.red
    @{split_para_from}=    Split String    ${paragraph}    at
    ${splited_para}=    Get From List    ${split_para_from}    1
    ${splite_para_to}=    Split String    ${splited_para}   
    ${email}=    Get From List    ${splite_para_to}    0
    Log    ${email} 
    Set Global Variable       ${email}

 Switch back to the main window
    Switch Window      MAIN
    Title Should Be    LoginPage Practise | Rahul Shetty Academy
    Input Password      id:password     ${valid_password}      
    Input Text      id:username    ${email}


# Parameterization

Close the browser session
    Close Browser