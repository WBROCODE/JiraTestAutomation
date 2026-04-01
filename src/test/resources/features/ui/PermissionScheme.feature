@PermissionScheme
Feature: Permission Scheme
  Background:
    Given I am logged in as an admin user with username "test" and password "test"
  Scenario Outline: As an admin I can create permission scheme with a team lead can manage sprints
    Given the project role "<roleName>" exists
    And I am on the permission schemes page
    When I create a new permission scheme with name "<psName>"
    And I change permission on the scheme "<psName>" to grant permission "<permission>" to role "<roleName>"
    Then I should see the permission "<permission>" is granted to the role "<roleName>"

    Examples:
      | psName | roleName    | permission     |
      | s1     | Team Lead   | Manage Sprints |
      | s2     | Team Lead   | Assign Issues  |
      | s3     | Developer   | Resolve Issues  |
      | s4     | QA          | Close Issues    |