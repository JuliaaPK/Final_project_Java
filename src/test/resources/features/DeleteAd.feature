Feature: Ad removal
  Scenario: Successful removal of Ad
    Given user authorized
    And ad is created
    And Ad card is opened
    When the user clicks the delete button
    Then card is not on the main page