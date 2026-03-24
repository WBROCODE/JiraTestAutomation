@groupManagement
Feature: Group Management

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login with username "test" and password "test"
    Then I should be logged in and see my avatar

  Scenario: Admin can create a group
    Given I navigate to the Group Browser page
    When I create a group with name "UITestGroup"
    Then the group "UITestGroup" should appear in the groups table

  Scenario: Admin can assign existing users to a group
    Given a test user "groupUser" is created via API
    And I navigate to the Group Browser page
    And a group "AssignGroup" is created via API
    When I navigate to the Group Browser page
    And I click edit members for group "AssignGroup"
    And I add user "groupUser" to the group
    Then the user "groupUser" should appear in the members list

  Scenario: Admin can filter users by group membership
    Given a test user "filterUser" is created via API
    And a group "FilterGroup" is created via API
    And user "filterUser" is added to group "FilterGroup" via API
    When I navigate to the Group Browser page
    And I click the member count for group "FilterGroup"
    Then I should see user "filterUser" in the group members page
