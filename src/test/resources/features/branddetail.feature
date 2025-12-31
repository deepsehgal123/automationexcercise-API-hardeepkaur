Feature: Automationexercise User Application

  As a user i want to test Automationexercise  Application
  @sanity @regression
Scenario: User should get all brand list
  Given Automationexercise application is running
  When I create get method
  And I verify getting all brand list

@smoke @regression
  Scenario: User should not add any brand
    Given Automationexercise application is running
    When I add new brand
    Then I verify response message "This request method is not supported." for brand