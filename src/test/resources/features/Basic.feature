@env
Feature: Basic

  Scenario: Verify Jira API is reachable
    Given I send a GET request to "/rest/api/3/myself" as "TEST" with "TEST"
    Then the response status should be valid

  Scenario: Open Jira login page
    Given I open the Jira login page
    Then the page title should contain "Dashboard"