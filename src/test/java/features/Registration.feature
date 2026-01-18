Feature: Registration Functionality
Background: page opening
  Given User should be in the registration page

  Scenario:TC-1- User should be able to enter information inside the fields
    When User enters username
    When User enters first name
    When User enters last name
    When User enters email
    When User enters password
    When User enters confirm password
    When User select types
    When User select country
    When User click on registration button
    Then Verify that user receive a confirmation massage


  Scenario: TC-2 userName is not be acceptable more than 12 characters
    When user enters invalid username with more than twelve characters
    Then Error message should be appeared in the UI