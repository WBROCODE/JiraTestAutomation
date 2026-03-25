@userManagement
Feature:userManagement Tests

#  Scenario Outline: Admin creates user with different inputs
#    Given I am logged in as "admin" "success"
#    And I navigate to the user create form
#    And I enter user details:
#      | username | <username> |
#      | email    | <email>    |
#      | password | <password> |
#    When I submit the form
#    Then I should see "<expected_result>"
#
#    Examples:
#      | username                   | email          | password | expected_result         |
#      | userManagementTest_Valid   | valid@test.com | Test@123 | admin-nav-heading       |
#      | userManagementTest_Invalid | invalid-email  | Test@123 | user-create-email-error |
#
#
#  Scenario Outline: Admin cannot create duplicate username
#    Given I am logged in as "admin" "success"
#    And I navigate to the user create form
#    And I enter user details:
#      | username | <username> |
#      | email    | <email>    |
#      | password | <password> |
#    When I submit the form
#    Then I should see "admin-nav-heading"
#    When I try to create another user with the same username
#    Then I should see "user-create-username-error"
#
#    Examples:
#      | username                     | email              | password |
#      | userManagementTest_Duplicate | duplicate@test.com | Test@123 |
#
#  @RequireRegularUser
#  Scenario: Admin can deactivate a user and filter by status
#    Given I am logged in as "admin" "success"
#    And I am on the user management page
#    And I search for "r_user" with "active" status
#    When I deactivate the first match user
#    When I search for "r_user" with "Inactive" status
#    Then I should see the user in the result list
#    Then I log out
#    Given I am logged in as "regular_user" "fail"
#    Then I should see "login-message"

  @RequireGroup
  @RequireRegularUserWithGroup
  Scenario: Admin can assign a user to a differetn group and filter by group
    Given I am logged in as "admin" "success"
    And I am on the user management page
    And I search for "r_user" with "r_user_group" group
    When I assign the first user to "r_group" group
    When I search for "r_user" with "r_group" group
    Then I should see the user in the result list
