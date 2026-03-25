Feature: Project Role Management

  Background:
    Given I am logged in as an admin user with username "test" and password "test"

  Scenario Outline: As an admin user I can create three project roles: team lead, developer, and QA
    Given I am on the Project Roles page using password "test" to get passed the web sudo
    When I input name "<roleName>" and description "<description>" for a project role
    And I click on Add Project Role button
    Then I should see the created project role name "<roleName>" in the project role table

    Examples:
      | roleName    | description                   |
      | Team Lead   | Leads the team and assigns tasks |
      | Developer   | Writes and maintains code        |
      | QA          | Tests and ensures quality       |

    Scenario: As an admin user I can add existing user to a project role
      Given the project role "Team Lead" exists
      And I am on the users and roles page of a project settings
      When I click add users to a role button
      And I input "t" and choose user "test" from autocomplete for user search
      And I choose a role "Team Lead"
      And I click add button
      Then I should see the user "test" with role "Team Lead" in the users and roles table
