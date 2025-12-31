Feature: Automationexercise User Application

  As a user i want to test Automationexercise  Application

  @sanity @regression
  Scenario: User should get search product
    Given Automationexercise application is running
    When I search product
    And I verify get detail of search product

  @smoke @regression
  Scenario: User should get error message with out enter search product parameter
    Given Automationexercise application is running
    When I search product without any product parameter
    Then I verify error message
