Feature: Automationexercise User Application

  As a user i want to test Automationexercise  Application

  @sanity @regression
  Scenario: User should get all product list
    Given Automationexercise application is running
    When I create get method
    And I verify getting all product list

  @smoke @regression
  Scenario: User should not add any product
    Given Automationexercise application is running
    When I add new product
    Then I verify response message "This request method is not supported."