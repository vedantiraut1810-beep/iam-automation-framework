Feature: Login functionality

  Scenario: Successful Login
    Given User launches the application
    When User enters valid username and password
    And User clicks Login button
    Then User should be logged in successfully
