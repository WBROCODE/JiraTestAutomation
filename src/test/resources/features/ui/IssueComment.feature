@IssueComment@RequireMockProject@Issue
Feature: As a developer user, I can add, edit and reply to the comments of an issue

  Scenario:
    Given I visit the jira page
    When I click on Log In button
    And I login as a "developer" user
    Then I should be logged in and see my avatar
    Given I visit the issue browse page for issue "r_issue_teamlead_task_todo"

    When I add a comment "This is a test comment"
    Then I check "This is a test comment" exists

    When I edit the previous comment to "This is an updated test comment"
    Then I check "This is an updated test comment" exists
    And "This is a test comment" doesn't exist.

    When I delete the comment "This is an updated test comment"
    Then I visit the issue browse page for issue "r_issue_teamlead_task_todo"
    And I check "This is an updated test comment" doesn't exist anymore


