Feature: Login Functionality

  Scenario: Valid login

    Given user launches application
    When user enters valid username and password
    And user clicks login button
    Then user should navigate to home page