Feature: Ad creation
  Scenario: Success Ad creation
    Given the user is logged in
    And the ad creation page is opened
    When the user fill the name filed and click on post button
    Then the name of ad appears on the main page