@api
Feature: Booking API

  Scenario: Create booking successfully

    Given user creates a booking
    Then booking should be created