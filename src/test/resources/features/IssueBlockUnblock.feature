@IssueBlockUnblock@RequireMockProject@Issue
Feature: As a team lead user, I can assign issues to different users.

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login as a "team lead" user
    Then I should be logged in and see my avatar
    Given I visit the issue browse page for issue "r_issue_teamlead_task_todo"

  Scenario Outline:

    When I click edit
    And I close the two pop-up dialogs

    And I click the arrow to the right of the  Linked Issues input
    And select <linked> from the Linked Issues pulldown menu.

    And I type in the issue search box <issue>
    And select <issue> issue from the pulldown menu.
    And click update button
    Then verify the issue is updated.

    Examples:
      | linked          | issue     |
      | "blocks"        | "r_issue_dev_bug_todo_sum"   |
      | "is blocked by" | "r_issue_qa_task_resolved_sum" |
