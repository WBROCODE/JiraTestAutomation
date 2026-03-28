@projectManagement
Feature: Project Management

  Scenario: Admin can create a Scrum project and associate an existing permission scheme
    Given I am logged in as an admin user with username "test" and password "test"
    When I create a Scrum software project from the Projects menu with name "AutoProject" and key "AP"
    And I open the Permissions page for the project
    And I associate the permission scheme "Default Permission Scheme"
    Then the project should be created successfully
    And the permission scheme should be "Default Permission Scheme"