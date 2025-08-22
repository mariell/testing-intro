Feature: Open Homepage
  Scenario: User can open the login page
    Given the user opens "https://www.saucedemo.com/"
    Then the logo is visible
    And the logo says "Swag Labs"



