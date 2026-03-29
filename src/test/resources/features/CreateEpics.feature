@createEpics@projectManagement
Feature: Create Epics

  @RequireMockProject
  Scenario Outline: Create epics with different roles
    Given I am logged in as "<role>" "success"
    And I navigate to the backlog page
    When I create an epic with epic name "<epicName>" and summary "<summary>"
    Then I should see epic creation result "<expectedResult>" for epic "<epicName>"

    Examples:
      | role      | epicName      | summary             | expectedResult |
      | lead      | Frontend dev  | Frontend dev tasks  | success        |
      | lead      | Backend dev   | Backend dev tasks   | success        |
      | dev       | Testing       | Testing tasks       | unauthorized   |