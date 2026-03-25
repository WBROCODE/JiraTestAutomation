@SearchApi
  Feature: Search

  @RequireMockProject
  Scenario Outline: Create permission scheme with different roles and name input
  Given I am authenticated as "<User>"
  When I create a permission scheme with name "<name>"
  Then status code should be <status>

  Examples:
  | User         | name           | status |
  | admin        | Valid Scheme   | 201    |