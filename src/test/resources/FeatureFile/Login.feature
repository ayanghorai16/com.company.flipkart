Feature: This feature is used to test Flipkart site
  user is able to navigate to Flipkart Site and validate login functionality

  Scenario Outline: Validate error message is getting displayed if user enter invalid username and password
    Given User navigate to the Flipkart website for testcase "<keyword>"
    Then Validate Flipkart icon is available on the page
    When "Login" button is getting displayed and user clicks on it
    Then "Login" heading is getting displayed
    When User enters username
    And  Click on "Request OTP" button
    Then User is able to see error message for entering invalid credential

    Examples:
      |keyword|
      |TC001|