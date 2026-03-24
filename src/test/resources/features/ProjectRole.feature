Feature: Project Role Management

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login with username "test" and password "test"
    Then I should be logged in and see my avatar

  Scenario Outline: As an admin user I can create three project roles: team lead, developer, and QA
    When I click on Administration button
    And I click on System from dropdown menu
    Then I should see an Administrator Access Page

    When I input my password "test" to access an administrative function
    And I click on confirm button
    Then I should see the Administration page

    When I click on Project roles at the system panel
    Then I should see the Project Roles page

    When I input name "<roleName>" and description "<description>" for a project role
    And I click on Add Project Role button
    Then I should see the created project role name "<roleName>" in the project role table

    Examples:
      | roleName    | description                   |
      | Team Lead   | Leads the team and assigns tasks |
      | Developer   | Writes and maintains code        |
      | QA          | Tests and ensures quality       |
