@roleApi
Feature: Role API Tests

  Scenario: Create a role with valid data
    Given I create a role with name "TestRole" and description "Test role description"
    Then the response status code should be 200
    And the response body should contain the role name

  Scenario: Create a role with duplicate name
    Given I create a role with name "DupRole" and description "First" and save as first
    And the first role creation response status code should be 200
    When I create another role with the same name "DupRole" and description "Second"
    Then the response status code should be 409

  Scenario: Create a role with empty name
    Given I create a role with name "" and description "Empty name role"
    Then the response status code should be 400

  Scenario: Create a role with very long name
    Given I create a role with a name longer than 255 characters
    Then the response status code should be 400
