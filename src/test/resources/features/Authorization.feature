Feature: User authorization
  Scenario: Success user authorization
    Given Authorization form is opened
    When the user enters correct email and password in authorization form
    Then the button "Выйти" is visible on the main page after authorization