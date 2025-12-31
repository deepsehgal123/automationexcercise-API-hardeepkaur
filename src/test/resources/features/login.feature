Feature: Login to Automationexercise application

  @sanity @regression
  Scenario: User should login with valid credential
    Given Automationexercise application is running
    When I login with valid credential
    And I verify "User exists!" message
  @smoke @regression
  Scenario: User should get error message without email field
    Given Automationexercise application is running
    When I login with only password
    And I verify "Bad request, email or password parameter is missing in POST request." error message

  @regression
  Scenario: Verify verifyLogin API does not support DELETE method
    Given Automationexercise application is running
    When I send DELETE request to the verifyLogin API
    Then I verify the error message "This request method is not supported."

  @regression
  Scenario: User should not login with invalid credential
    Given Automationexercise application is running
    When I login with invalid credential
    Then I get error message "User not found!"
