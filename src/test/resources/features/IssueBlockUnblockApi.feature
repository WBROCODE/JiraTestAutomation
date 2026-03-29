@IssueBlockUnblockApi@RequireMockProject@IssueAPI
Feature: As a team lead user, I can specify if the current issue is blocked by or is blocking other issues.

  Scenario Outline:
    Given I'm a "team lead" user
    When I link issue "r_issue_teamlead_task_todo" with relation <linked> to issue <issue> by API
    Then issue "r_issue_teamlead_task_todo" should show relation <linked> to issue <issue> by API

    Examples:
      | linked          | issue                          |
      | "blocks"        | "r_issue_dev_bug_todo_sum"     |
      | "is blocked by" | "r_issue_qa_task_resolved_sum" |
