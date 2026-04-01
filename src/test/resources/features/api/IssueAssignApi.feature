@IssueAssignApi@RequireMockProject@IssueAPI
Feature: As a team lead user, I can assign issues to different users.

  Scenario:

    Given I'm a "team lead" user
    When I assign issue "r_issue_teamlead_task_todo" to user "r_user_dev" by API
    Then the assign issue response status should be 204
    And issue "r_issue_teamlead_task_todo" should be assigned to user "r_user_dev" by API
