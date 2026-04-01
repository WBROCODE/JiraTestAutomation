@projectRoleApi
Feature: Project and Project Role API Tests

  Scenario: Create a Scrum project with valid data
    Given I create a project with key "TPSD" and name "TestProjectSD" with default permission
    Then the response status code should be 201

  Scenario: Create a project with empty key
    Given I create a project with key "" and name "NoKeyProject" with default permission
    Then the response status code should be 400

  Scenario: Create a project with duplicate key
    Given I create a project with key "DPSD" and name "DupProject1" with default permission and save as first
    And the first project creation response status code should be 201
    When I create another project with the same key "DPSD" and name "DupProject2" with default permission
    Then the response status code should be 400

  Scenario: Add user to a project role successfully
    Given a project and a role and a user are initialized
    When I add the user to the project role
    Then the response status code should be 200

  Scenario: Add user to the same role twice
    Given a project and a role and a user are initialized
    And the user is already added to the project role
    When I add the user to the project role again
    Then the response status code should be 404

  Scenario: Add a non-existing user to a project role
    Given a project and a role are initialized
    When I add a non-existing user to the project role
    Then the response status code should be 410

  Scenario: Add user to a non-existing role
    Given a project and a user are initialized
    When I add the user to a non-existing role in the project
    Then the response status code should be 404

  Scenario: Get users in a project role
    Given a project and a role and a user are initialized
    And the user is already added to the project role
    When I get users in the project role
    Then the response status code should be 200
    And the response should contain the user

  Scenario: Get users in a non-existing role
    Given a project is initialized
    When I get users in a non-existing role in the project
    Then the response status code should be 404

  Scenario: Get users in an empty role
    Given a project and a role are initialized
    When I get users in the project role
    Then the response status code should be 200
    And the response should have empty actors
