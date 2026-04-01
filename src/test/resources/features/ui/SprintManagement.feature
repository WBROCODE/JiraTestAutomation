@SprintManagement
Feature: Sprint Management
  @RequireMockProjectNoSprint
  Scenario Outline: Create and start sprint with different roles and inputs
    Given I am logged in as "<role>" "success"
    And I navigate to the backlog page
    When I create a sprint with name "<sprintName>"
    Then I should see "<expected_result>"
    And I attempt to set the sprint to "<state>"

    Examples:
      | role         | sprintName        | expected_result           | state     |
      | lead         | Sprint 1          | none                      | active    |
      | lead         |                   | ghx-sprint-name-errors    | none      |

    @RequireMockProject
    Scenario: drag issue to sprint
      Given I am logged in as "lead" "success"
      And I navigate to the backlog page
      And I can drag "r_issue_dev_bug_todo_sum" to sprint

    @RequireMockProject
    Scenario: view issue as dev
      Given I am logged in as "dev" "success"
      And I navigate to the issue page
      Then I should see "issue-content"

  @RequireMockProject
  Scenario: End Current Sprint
    Given I am logged in as "lead" "success"
    And I navigate to the backlog page
    And I attempt to set the sprint to "inactive"

  @RequireMockProject
  Scenario: End Current Sprint
    Given I am logged in as "lead" "success"
    And I navigate to the backlog page
    And I attempt to set the sprint to "inactive"
    And I navigate to the Report Page
    And I download the page