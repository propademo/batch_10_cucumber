
Feature: Practice page functionality

  Background: page opening
    Given user is in the practice page

  Scenario: user should be able to test all radio option
    Given radio option 1 got Autoselected
    When user selects radio option2
    Then radio option1 got deselected
    When user selects radio option3
    Then radio option2 got deselected

  Scenario: user should be able to test all dropdown option
    When user selects dropdown option1
    When user selects dropdown option2
    Then user selects dropdown option3

  Scenario: user should be able to check and uncheck checkbox
    When user checks checkbox1
    Then checkbox1 should be selected
    When user checks checkbox2
    Then checkbox2 should be selelcted
    When user unchecks checkbox1
    Then checkbox1 should be deselcted
    Then user unchecks checkbox2
    Then checkbox2 should be deselected

  Scenario: user should be able to mouse hover
    Then user mouse hovers


  Scenario: user should be able to enter and get alert
    When user enters name for alert
    When user clicks tryIt button for alert and verify the text
    When user enters name for alert
    Then user clicks confirm button for alert and verify the text
    Then user select cancel to dismiss the alert

  Scenario: user should be able to click for wait
    When user clicks click here button for wait

  Scenario: user should be able to check and wait
    When user checks checkbox and wait for click button to appear

  Scenario: user should be able click and open new window
    When user clicks Open Window button to open new window
    Then verify a text in the new windows
    Then verify that user returns to first window

  Scenario: user should be able to click to display element
    Then user clicks on clickit button to display element
  @Smoke
  Scenario: user should be able to work inside frame
    When user click on Accounts
    When user login using valid credential
    Then a text of login successful and account number should be displayed