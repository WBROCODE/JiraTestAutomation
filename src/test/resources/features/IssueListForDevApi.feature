@IssueListForDevApi@RequireMockProject@Issue
Feature: As a developer user, I can view all the issues assigned to me

  Scenario:
    Given I'm a "team lead" user
    When I assign issue "r_issue_teamlead_task_todo" to user "r_user_dev" by API
    And I assign issue "r_issue_dev_bug_todo_sum" to user "r_user_dev" by API
    Given I'm a "developer" user
    When I login
    Then I should see "r_issue_teamlead_task_todo" and "r_issue_dev_bug_todo_sum" assigned to me

