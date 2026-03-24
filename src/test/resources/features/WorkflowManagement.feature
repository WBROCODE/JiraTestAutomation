@workflowManagement
Feature: Workflow Management

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login with username "test" and password "test"
    Then I should be logged in and see my avatar

  Scenario: Admin can create a workflow
    Given I navigate to the Workflow admin page
    When I create a new workflow with name "TestWF" and description "test workflow"
    Then the workflow "TestWF" should appear on the page

  Scenario: Admin can view Scrum board columns
    Given a scrum project "WFTP" is set up via API with board and sprint
    When I navigate to the board settings columns page
    Then I should see the default scrum board columns

  Scenario: Developer transitions issue from To Do to In Progress to Resolved
    Given a scrum project "WFTD" is set up via API with board and sprint
    And an issue "DevTask" is created in project "WFTD" via API
    When I navigate to the issue "DevTask" detail page
    And the issue "DevTask" is transitioned to "In Progress" via API
    Then the issue "DevTask" status should be "In Progress" via API
    When the issue "DevTask" is transitioned to "Resolved" via API
    Then the issue "DevTask" status should be "Resolved" via API

  Scenario: QA closes a resolved issue
    Given a scrum project "WFTQ" is set up via API with board and sprint
    And an issue "QATask" is created in project "WFTQ" via API
    And the issue "QATask" is transitioned to "Resolved" via API
    When I navigate to the issue "QATask" detail page
    And the issue "QATask" is transitioned to "Closed" via API
    Then the issue "QATask" status should be "Closed" via API
