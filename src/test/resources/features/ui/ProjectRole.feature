@ProjectRole
Feature: Project Role Management

  Background:
    Given I am logged in as an admin user with username "test" and password "test"

  Scenario Outline: As an admin user I can create three project roles: team lead, developer, and QA
    Given I am on the Project Roles page
    When I input name "<roleName>" and description "<description>" for a project role
    And I click on Add Project Role button
    Then I should see the created project role name "<roleName>" in the project role table

    Examples:
      | roleName    | description                   |
      | Team Lead   | Leads the team and assigns tasks |
      | Developer   | Writes and maintains code        |
      | QA          | Tests and ensures quality       |

    Scenario Outline: As an admin user I can add existing user to a project role
      Given the project role "<roleName>" exists
      And the user "<user>" exists
      And I am on the users and roles page of a project settings
      When I click add users to a role button
      And I input "t" and choose user "<user>" from autocomplete for user search
      And I choose a role "<roleName>"
      And I click add button
      Then I should see the user "<user>" with role "<roleName>" in the users and roles table

      Examples:
        | user    | roleName  |
        | test    | Team Lead |
        | test1   | Developer |
        | test2   | QA        |

    Scenario Outline: As an admin user I can filter users in a project based on their roles
      Given the project role "<roleName>" exists
      And the user "<user>" exists
      And I am on the users and roles page of a project settings
      And the user "<user>" with role "<roleName>" is in the users and roles tables
      When I click on the Roles drop down menu
      And select the role "<roleName>" I want to filter
      Then I should see the user "<user>" in the users and roles table

      Examples:
        | user    | roleName  |
        | test    | Team Lead |
        | test1   | Developer |
        | test2   | QA        |
