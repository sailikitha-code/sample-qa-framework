@api
Feature: Auth API

  Scenario: Generate authentication token

    Given user generates auth token
    Then token should be generated