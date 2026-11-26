
Feature: Login

  Background:
    Given the customer is on the Login page

  @positive
  Scenario Outline: Customer logs in with valid credentials
    Given the customer has an existing account
    When the customer enters the following login details:
      | Username or Email | <usernameOrEmailData> |
      | Password          | <passwordData>        |
    And the customer clicks the "LOG IN" button
    Then the system redirects the customer to their account dashboard
    And the system displays the message "<successMessage>"

    Examples:
      | usernameOrEmailData | passwordData | successMessage                                         |
      | aine@gmail.com      | Aine@2008    | Hello aine@gmail.com (not aine@gmail.com? Log out)     |
      | aine@gmail.com      | Aine@2008    | Hello aine@gmail.com (not aine@gmail.com? Log out)     |

  @negative
  Scenario Outline: System prevents a customer from logging in with invalid credentials
    When the customer enters the following login details:
      | Username or Email | <usernameOrEmailData> |
      | Password          | <passwordData>        |
    And the customer clicks the "LOG IN" button
    Then the system displays the error message "<errorMessage>"
    And the system does not authenticate the customer
    And the system keeps the customer on the "Login" page

    Examples:
      | usernameOrEmailData | passwordData        | errorMessage                                                                                                               |
      | unknownuser         | ValidPassword123!   | The username unknownuser is not registered on this site. If you are unsure of your username, try your email address instead. |
      |                     |                     | Username is required.                                                                                                      |
      |                     | AnyPassword123!     | Username is required.                                                                                                      |
      | customer            | IncorrectPass456!   | The username customer is not registered on this site. If you are unsure of your username, try your email address instead.  |
      | unknownmember       |                     | The password field is empty.                                                                                               |
      | george123           | InvalidPassword123! | The username george123 is not registered on this site. If you are unsure of your username, try your email address instead. |
      | Mike123             | InvalidPassword123! | The username Mike123 is not registered on this site. If you are unsure of your username, try your email address instead.   |
