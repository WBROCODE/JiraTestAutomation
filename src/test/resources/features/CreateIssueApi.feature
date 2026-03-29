@CreateIssueAPI@RequireMockProject@IssueAPI
Feature: As a team lead user, I can create issues that belong to different epics and priorities in the backlog.

  Scenario:
      Given I'm a "team lead" user
      When I login ,create an issue and specify its priority
      Then I verify the creation is successful.

