@loggedin @logout
Feature: Logout Functionality
  As a logged-in user
  I want to logout from the application
  So that my session is securely ended

  Scenario: User logs out successfully
    Given user is logged into the application
    When user clicks the menu button
    And user clicks logout
    Then user should see the login page
