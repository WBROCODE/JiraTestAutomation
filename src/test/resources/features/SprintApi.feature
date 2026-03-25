@sprintApi
Feature: Sprint API Test

  Background:
    Given default admin credentials are available
    And a project alias "SP" named "SprintProject" exists

  Scenario: Create sprint successfully
    When I create a sprint "SprintA" for project alias "SP"
    Then the sprint response status code should be 201
    And the response sprint name should be "SprintA"

  Scenario: Create sprint with invalid board should fail
    When I create a sprint "BadSprint" with board id "999999"
    Then the sprint response status code should be 404

  Scenario: Activate sprint successfully
    Given a sprint "SprintA" exists for project alias "SP"
    When I activate sprint "SprintA" for project alias "SP"
    Then the sprint response status code should be 200
    And the sprint state in response should be "active"

  Scenario: Add issue to sprint successfully
    Given an issue summary "Issue1" of type "Task" exists in project alias "SP"
    And a sprint "SprintA" exists for project alias "SP"
    And sprint "SprintA" is activated for project alias "SP"
    When I add issue "Issue1" to sprint "SprintA"
    Then the sprint response status code should be 204

  Scenario: Add invalid issue to sprint should fail
    Given a sprint "SprintA" exists for project alias "SP"
    And sprint "SprintA" is activated for project alias "SP"
    When I add invalid issue key "FAKE-123" to sprint "SprintA"
    Then the sprint response status code should be 400

  Scenario: Get sprint issues successfully
    Given an issue summary "Issue1" of type "Task" exists in project alias "SP"
    And a sprint "SprintA" exists for project alias "SP"
    And sprint "SprintA" is activated for project alias "SP"
    And issue "Issue1" is added to sprint "SprintA"
    When I get issues for sprint "SprintA"
    Then the sprint response status code should be 200
    And the sprint issues response should contain issue "Issue1"

  Scenario: Complete sprint successfully
    Given a sprint "SprintA" exists for project alias "SP"
    And sprint "SprintA" is activated for project alias "SP"
    When I complete sprint "SprintA" for project alias "SP"
    Then the sprint response status code should be 200
    And the sprint state in response should be "closed"
