@IssueListForDev@RequireMockProject@Issue
Feature: As a developer user, I can view all the issues assigned to me

  Scenario:

    Given I visit the jira page
    When I click on Log In button
    And I login as a "team lead" user
    Then I should be logged in and see my avatar

    Given I visit the issue browse page for issue "r_issue_dev_bug_todo_sum"

    When I click edit
    And I close the two pop-up dialogs

    And I type "r_user_dev" in the Assignee input box
    And choose the "r_user_dev" user
    And click update button
    Then verify the issue is updated.
    And I click on Log out

    When I click on Log In button
    And I login as a "developer" user
    Then I should be logged in and see my avatar

    Given I click the navbar element "Issues"
    And I click on the My open issues from the pulldown menu
    Then I should see the issue "r_issue_dev_bug_todo_sum"



