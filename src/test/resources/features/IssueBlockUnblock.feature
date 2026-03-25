@IssueBlockUnblock
Feature: test issue edit page

  Background:
    Given I visit the jira page
    When I click on Log In button
    And I login with username "test" and password "test"
    Then I should be logged in and see my avatar
    Given I visit the issue browse page for issue "BEAC-27"

  Scenario Outline:

    When I click edit
    And I click the arrow to the right of the  Linked Issues input
    And select <linked> from the Linked Issues pulldown menu.
    And I click the arrow to the right of the Issue input
    And select <issue> issue from the pulldown menu.
    And click update button
    Then verify the issue is updated.

    Examples:
      | linked          | issue     |
      | "blocks"        | "block"   |
      | "is blocked by" | "blocked" |
