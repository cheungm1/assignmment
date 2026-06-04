Feature: Jupiter Toys contact and cart flows

  Background:
    Given I am on the home page

  @contact-validation
  Scenario: Validate mandatory errors on contact submission
    When I navigate to the contact page
    And I submit the contact form
    Then I should see mandatory field errors
    When I populate mandatory contact fields with "John" "john@example.com" "Please call me back"
    Then mandatory field errors should be gone

  @contact-success
  Scenario Outline: Submit contact form successfully five times
    When I navigate to the contact page
    And I populate mandatory contact fields with "<forename>" "<email>" "<message>"
    And I submit the contact form
    Then I should see a successful submission message for "<forename>"

    Examples:
      | forename | email              | message                   |
      | Jane     | jane1@example.com  | Feedback run 1            |
      | Jane     | jane2@example.com  | Feedback run 2            |
      | Jane     | jane3@example.com  | Feedback run 3            |
      | Jane     | jane4@example.com  | Feedback run 4            |
      | Jane     | jane5@example.com  | Feedback run 5            |

  @cart
  Scenario: Verify cart item prices and totals
    When I navigate to the shop page
    And I buy 2 of "Stuffed Frog"
    And I buy 5 of "Fluffy Bunny"
    And I buy 3 of "Valentine Bear"
    And I go to the cart page
    Then the cart should show these line item prices
      | product         | price |
      | Stuffed Frog    | 10.99 |
      | Fluffy Bunny    | 9.99  |
      | Valentine Bear  | 14.99 |
    And each cart subtotal should be correct
    And the cart total should equal the sum of subtotals

