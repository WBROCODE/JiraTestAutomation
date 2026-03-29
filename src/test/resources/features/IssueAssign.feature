@IssueAssign@RequireMockProject@Issue
Feature: As a team lead user, I can specify if the current issue is blocked by or is blocking other issues.


  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login as a "team lead" user
    Then I should be logged in and see my avatar
    Given I visit the issue browse page for issue "r_issue_dev_bug_todo_sum"

  Scenario:

    When I click edit
    And I close the two pop-up dialogs

    And I type "r_user_dev" in the Assignee input box
    And choose the "r_user_dev" user
    And click update button
    Then verify the issue is updated.
