@SprintManagement
Feature: Sprint Management
  @RequireMockProjectNoSprint
  Scenario Outline: Create and start sprint with different roles and inputs also drag issue to sprint
    Given I am logged in as "<role>" "success"
    And I navigate to the backlog page
    When I create a sprint with name "<sprintName>"
    Then I should see "<expected_result>"
    And I drage issue to "<sprintName>"
    And I attempt to set the sprint to "<state>"

    Examples:
      | role         | sprintName        | expected_result           | state     |
      | lead         | Sprint 1          | none                      | active    |
      | lead         |                   | ghx-sprint-name-errors    | none      |
      | dev          | Unauthorized      | none                      | none      |