Feature: Edit ad
  Scenario: Success edit ad
    Given the user is authorized
    And the ad is created
    When the user edit name of ad and save changes
    Then updated name of ad appears on the main page