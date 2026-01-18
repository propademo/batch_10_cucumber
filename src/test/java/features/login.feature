Feature: Login Functionality

Background: Page opening
  Given user is in the login page
  @Smoke
  Scenario: Valid user should Login to the upright forum Application
    When user enters username
    And user enters password
    And user click on login Button
    Then user should be redirected to the profile page


  Scenario Outline: Valid user should Login to the Upright Forum application
    When user enters valid or invalid <username> and <password>
    And user click on login Button
    Then verify that user receive an error <message>
    Examples:
      | username    | password   | message                                    |  |  |  |
      | "DemoUser"  | "Demo@456" | "Password is incorrect. Please try again." |  |  |  |
      | "DemoUser1" | "Demo@123" | "Password is incorrect. Please try again"  |  |  |  |
      | "DemoUser1" | "Demo@456" | "Password is incorrect. Please try again." |  |  |  |
