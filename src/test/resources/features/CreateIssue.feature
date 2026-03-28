@CreateIssue@RequireMockProject@Issue
Feature: As a team lead user, I can create issues that belong to different epics and priorities in the backlog.

  Scenario:
    Given I visit the jira page
    When I click on Log In button
    And I login as a "team lead" user
    Then I should be logged in and see my avatar
    And click Create button
    And fill in the Summary field with "test"
    And choose high from the Priority drowndown menu
#    And choose from the Epic Link dropdown menu
    And choose from click Create
    Then verify the issue exists.