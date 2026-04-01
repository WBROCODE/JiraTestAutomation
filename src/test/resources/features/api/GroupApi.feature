@groupApi
Feature: Group API Testing

  Scenario: Create group successfully
    Given I create a group named "apiGroup" by API
    Then the group api response status code should be 201
    And the response should contain the created group name

  Scenario: Add user to group successfully and verify by get members
    Given a group and a user are initialized
    And the user is already added to the group
    When I get members in the group
    Then the group api response status code should be 200
    And the response should contain the group user

  Scenario: Add user to non-existing group
    Given a user is initialized
    When I add the user to a non-existing group
    Then the group api response status code should be 404

  Scenario: Add non-existing user to group
    Given a group is initialized
    When I add a non-existing user to the group
    Then the group api response status code should be 400

  Scenario: Add same user to same group again
    Given a group and a user are initialized
    And the user is already added to the group
    When I add the user to the group again
    Then the group api response status code should be 400

  Scenario: Get members in non-existing group
    When I get members in a non-existing group
    Then the group api response status code should be 404

  Scenario: Create duplicate group
    Given I create a group with name "dupGroup" by group API and save as first
    And the first group creation response status code should be 201
    When I create another group with the same name "dupGroup" by group API
    Then the group api response status code should be 400