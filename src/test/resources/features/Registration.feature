Feature: User registration
  Scenario: Success user registration
    Given Registration form is opened
    When the user enters correct email and password
    Then the button "Выйти" is visible on the main page

  Scenario: Repeated user registration
    Given Registration form is opened
    When the user enters an existing email and password into the registration form
    Then below the email field appears text "Ошибка"