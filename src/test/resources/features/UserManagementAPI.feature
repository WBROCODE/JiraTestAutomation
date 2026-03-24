@userManagementAPI
Feature: User Management API

  Scenario Outline: Admin user can create a user, update user status, and search user through status filter
    When I create a user with username "<username>", password "<password>", and emailAddress "<emailAddress>"
    Then I should get a response status 201

    When I deactivate a user with username "<username>"
    Then I should get a response status 200
    And The user cannot login with username "<username>" and password "<password>" anymore
    And I can view the user "<username>" in the result set after I apply the user status filter

    Examples:
      | username | password    | emailAddress |
      | car   | abracadabra | car@atlassian.com |

