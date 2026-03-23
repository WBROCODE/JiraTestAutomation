@userManagement
Feature: User Management
  Scenario: As an admin user I can create a user
    Given I visit the jira login page
    When I login with username "test" and password "test"
    Then I should be logged in and see the header "System Dashboard"