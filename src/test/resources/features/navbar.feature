@navbar
@env
Feature: Navbar

  Scenario: Click all supported top navbar elements
    Given I'm logged in
    And I am on the Jira home page
    When I click the navbar element "dashboards"
    And I click the navbar element "projects"
    And I click the navbar element "issues"
    And I click the navbar element "boards"
    And I click the navbar element "plans"
    And I click the navbar element "search"
    # Create must be clicked last because it opens a modal overlay.
    And I click the navbar element "create"
    Then the Jira page remains open
