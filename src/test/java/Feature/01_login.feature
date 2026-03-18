@login
Feature: Login Functionality
  As a user of SauceDemo
  I want to login with valid and invalid credentials
  So that I can verify authentication works correctly

  Scenario: Successful login with valid credentials
    Given user navigates to the SauceDemo login page
    When user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then user should be redirected to the inventory page

  # IMPROVEMENT: Added negative test scenario
  Scenario: Failed login with invalid credentials
    Given user navigates to the SauceDemo login page
    When user enters username "invalid_user"
    And user enters password "wrong_password"
    And user clicks on login button
    Then user should see an error message "Username and password do not match"

  # IMPROVEMENT: Locked out user scenario
  Scenario: Login attempt with locked out user
    Given user navigates to the SauceDemo login page
    When user enters username "locked_out_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then user should see an error message "Sorry, this user has been locked out"
