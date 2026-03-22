Feature: Verify the login functionality

  Scenario: Verify with valid username and password
    Given user is on sauce demo login page
    When user login with valid credentials
    And click on login button
    Then login should be successful