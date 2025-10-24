Feature: Verify Login Functionality of Application

  @SmokeTest
  Scenario: Successful Login with Valid Credentials
    Given I navigate to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    When I enter the following credentials:
      | username | password |
      | Admin    | admin123 |
    Then I should see the dashboard page