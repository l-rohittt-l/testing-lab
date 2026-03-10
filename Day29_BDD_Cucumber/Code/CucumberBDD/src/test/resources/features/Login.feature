Feature: SauceDemo Login

  Scenario: Successful login
    Given I launch the browser
    When I open the login page
    And I enter valid username and password
    And I click on login button
    Then I should be logged in successfully