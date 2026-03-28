@IssueCommentApi@RequireMockProject@IssueAPI
Feature: As a developer user, I can add, edit and reply to the comments of an issue

  Scenario:
    Given I'm a "developer" user
    When I add a comment "Developer API comment" to issue "r_issue_dev_bug_todo_sum" by API
    And I edit the comment to "Developer API comment edited" by API
    And I reply to the comment with "Developer API reply comment" by API
    Then I should see the updated and reply comments on the issue by API
