@PermissionSchemeApi
Feature: Permission Scheme API
  @RequireRegularUser
  Scenario Outline: Create permission scheme with different roles and name input
    Given I am authenticated as "<User>"
    When I create a permission scheme with name "<name>"
    Then status code should be <status>

    Examples:
      | User         | name           | status |
      | admin        | Valid Scheme   | 201    |
      | admin        |                | 400    |
      | regular_user | Valid Scheme   | 403    |
      | no_login     | Valid Scheme   | 401    |

  @RequireRegularUser
  @RequirePermissionScheme
  @RequireRole
  Scenario Outline: Add permission to scheme with different users
    Given I am authenticated as "<User>"
    When I add permission "<Capability>" to scheme for a role
    Then status code should be <status>

    Examples:
      | User         | Capability        | status |
      | admin        | BROWSE_PROJECTS   | 201    |
      | admin        | CREATE_ISSUES     | 201    |
      | admin        | EDIT_ISSUES       | 201    |
      | regular_user | BROWSE_PROJECTS   | 403    |
      | no_login     | BROWSE_PROJECTS   | 401    |