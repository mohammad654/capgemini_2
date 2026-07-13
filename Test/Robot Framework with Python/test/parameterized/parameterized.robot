
*** Settings ***
Documentation   This is a test suite for login page
Library    SeleniumLibrary
Library    OperatingSystem
Library    Collections
Library    String
*** Variables ***
${CSV_FILE}           data.csv
${URL}                https://rahulshettyacademy.com/loginpagePractise/
${BROWSER}            Chrome
${error_message}      Incorrect username/password.
${error_message_CSS}  css:.alert-danger

*** Keywords ***
Read CSV File
    ${content}=    Get File    ${CSV_FILE}
    @{lines}=    Split To Lines    ${content}
    @{data}=    Create List
    FOR    ${line}    IN    @{lines}
        ${line}=    Strip String    ${line}    # Removes extra spaces
        Run Keyword If    '${line}' == ''    Continue For Loop  # Skip empty lines
        @{row}=    Split String    ${line}    ,
        Run Keyword If    len(@{row}) < 2    Continue For Loop  # Skip incomplete rows
        Append To List    ${data}    ${row}
    END
    RETURN    ${data}

Open Browser and fill login form
    [Arguments]     ${username}    ${password}
    Open Browser    ${URL}    ${BROWSER}
    Input Text      id:username    ${username}
    Input Text      id:password    ${password}
    Click Button    id:signInBtn

Login Test Should Fail
    [Arguments]    ${username}    ${password}
    Open Browser and fill login form    ${username}    ${password}
    Wait Until Element Is Visible  css:.alert-danger
    ${result} =    Get Text   ${error_message_CSS}
    Should Be Equal As Strings    ${result}    Incorrect username/password.
    Element Text Should Not Be    ${error_message_CSS}    Invalid username/password


Login Test Should Pass
    [Arguments]    ${username}    ${password}
    Open Browser and fill login form    ${username}    ${password}
    Close Browser

*** Test Cases ***
Run Tests with CSV Data
    ${data}=    Read CSV File
    FOR    ${row}    IN    @{data}
        Log    Running test with: ${row}
        Run Keyword If    '${row}[2]' == 'fail'    Login Test Should Fail    ${row}[0]    ${row}[1]
        Run Keyword If    '${row}[2]' == 'pass'    Login Test Should Pass    ${row}[0]    ${row}[1]
    END