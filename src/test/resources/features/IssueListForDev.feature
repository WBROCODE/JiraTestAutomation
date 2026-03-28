@IssueListforDev@RequireMockProject@Issue
Feature: As a developer user, I can view all the issues assigned to me

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login as a "developer" user
    Then I should be logged in and see my avatar

    Given I click the navbar element "Issues"
    And I click on the My open issues from the pulldown menu

