@CreateIssue
Feature: team leader can create issues

  Scenario:
    Given I visit the jira page
    When I click on Log In button
    And I login with username "test" and password "test"
    Then I should be logged in and see my avatar
    And click Create button
    And fill in the Summary field with "test"
    And choose high from the Priority drowndown menu
#    And choose from the Epic Link dropdown menu
    And choose from click Create
    Then verify the issue exists.