@IssueAssign
Feature: admin can assign an issue to someone

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login with username "test" and password "test"
    Then I should be logged in and see my avatar
    Given I visit the issue browse page for issue "BEAC-27"

  Scenario:

    When I click edit
    And I click the arrow to the right of the Assignee input
    And choose the test user
    And click update button
    Then verify the issue is updated.

