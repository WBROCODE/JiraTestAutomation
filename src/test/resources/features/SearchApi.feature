@SearchApi
  Feature: Search

  @RequireMockProject
  Scenario Outline: Search issues with different JQL conditions
    Given I am authenticated as "<User>"
    When I search issues with JQL "<jql>"
    Then status code should be <status>
    And the result size should be <resultCount>

    Examples:
      | User        | jql                                                   | status     | resultCount |
      | lead        |                                                       | 200        | 5           |
      | lead        | AND assignee = currentUser()                          | 200        | 5           |
      | lead        | AND summary ~ '_sum'                                  | 200        | 4           |
      | lead        | AND issuetype = 'Bug'                                 | 200        | 3           |
      | lead        | AND status = 'To Do'                                  | 200        | 4           |
      | no_login    |                                                       | 401        | 0           |