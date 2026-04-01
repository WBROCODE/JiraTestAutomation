# Jira Test Automation Framework

A BDD test automation framework for Jira Server, covering both REST API and UI (Selenium) tests. Built with Cucumber, TestNG, RestAssured, and Selenium WebDriver.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 8 | Language |
| Maven | Build & dependency management |
| Selenium WebDriver 3 | Browser automation |
| RestAssured 5 | REST API testing |
| Cucumber 7 | BDD / Gherkin feature files |
| TestNG 7 | Test runner |
| WebDriverManager | Automatic browser driver setup |

## Project Structure

```
src/test/
├── java/
│   ├── Api/                          # REST API wrapper classes
│   │   ├── BaseApi.java              #   Shared request spec (base URL, headers)
│   │   ├── ProjectApi.java           #   Project & project role endpoints
│   │   ├── RoleApi.java              #   Role CRUD endpoints
│   │   ├── IssueApi.java             #   Issue CRUD & transitions
│   │   ├── GroupApi.java             #   Group management endpoints
│   │   ├── UserApi.java              #   User management endpoints
│   │   ├── BoardApi.java             #   Scrum board endpoints
│   │   ├── SprintApi.java            #   Sprint endpoints
│   │   └── ...
│   │
│   ├── Driver/                       # Framework infrastructure
│   │   ├── DriverFactory.java        #   Singleton WebDriver management
│   │   ├── SenarioContext.java       #   Thread-safe data sharing between steps
│   │   └── ContextInitlizer.java     #   API-based test data setup helpers
│   │
│   ├── Page/                         # Page Object Model classes
│   │   ├── base/
│   │   │   └── BasePage.java         #   Shared driver, wait, click utilities
│   │   ├── admin/                    #   Jira admin pages
│   │   │   ├── GroupBrowserPage.java
│   │   │   ├── EditGroupMembersPage.java
│   │   │   ├── WorkflowBrowserPage.java
│   │   │   ├── UserManagementPage.java
│   │   │   ├── CreatUserPage.java
│   │   │   └── ...
│   │   ├── board/                    #   Scrum board pages
│   │   │   ├── BoardConfigPage.java
│   │   │   └── BackLogPage.java
│   │   ├── issue/                    #   Issue-related pages
│   │   │   ├── IssueDetailPage.java
│   │   │   ├── IssueEditPage.java
│   │   │   ├── CreateIssuePage.java
│   │   │   └── ...
│   │   └── common/                   #   Shared pages (login, nav, dashboard)
│   │       ├── LoginPage.java
│   │       ├── NavBar.java
│   │       ├── DefaultDashboardPage.java
│   │       └── ...
│   │
│   ├── StepDef/                      # Cucumber step definitions
│   │   ├── hooks/
│   │   │   └── Hooks.java            #   @Before/@After lifecycle hooks
│   │   ├── api/                      #   API test steps
│   │   │   ├── RoleApiStep.java
│   │   │   ├── GroupApiStep.java
│   │   │   ├── SprintApiStep.java
│   │   │   └── ...
│   │   └── ui/                       #   UI test steps
│   │       ├── GroupManagementStep.java
│   │       ├── WorkflowManagementStep.java
│   │       ├── LoginStep.java
│   │       └── ...
│   │
│   └── TestRunner.java               # Cucumber-TestNG entry point
│
└── resources/
    └── features/                     # Gherkin feature files
        ├── api/                      #   API test scenarios
        │   ├── RoleApi.feature
        │   ├── ProjectRoleApi.feature
        │   ├── GroupApi.feature
        │   └── ...
        └── ui/                       #   UI test scenarios
            ├── GroupManagement.feature
            ├── WorkflowManagement.feature
            ├── Login.feature
            └── ...
```

## Prerequisites

- Java 8+
- Maven 3.6+
- A running Jira Server instance (tested with Jira Software 11.3.3)
- Chrome browser (WebDriverManager handles chromedriver automatically)

### Local Jira Setup (Docker)

```bash
docker run -d --name jira \
  -p 8080:8080 \
  atlassian/jira-software:11.3.3
```

## Configuration

1. Copy `.env.example` to `.env` and fill in your Jira admin credentials:

```
JIRA_ADMIN_USER=admin
JIRA_ADMIN_PASS=admin
```

2. The default Jira URL is `http://localhost:8080`. Override with `-DbaseUrl`:

```bash
mvn test -DbaseUrl=http://your-jira-host:8080
```

## Test Tags

| Tag | Type | Scenarios | Description |
|-----|------|-----------|-------------|
| `@roleApi` | API | 4 | Create role, duplicate name, empty name, long name |
| `@projectRoleApi` | API | 10 | Create project, assign user to role, get role members, edge cases |
| `@groupApi` | API | - | Group management API tests |
| `@groupManagement` | UI | 3 | Create group, assign users, filter by group |
| `@workflowManagement` | UI | 4 | Create workflow, board columns, issue transitions |
| `@userManagement` | UI | - | Login and user creation tests |

## Running Tests

```bash
# Run all tests
mvn clean test

# Run a specific suite by tag
mvn clean test -Dcucumber.filter.tags="@groupManagement"
mvn clean test -Dcucumber.filter.tags="@workflowManagement"
mvn clean test -Dcucumber.filter.tags="@roleApi or @projectRoleApi"

# Run multiple suites
mvn clean test -Dcucumber.filter.tags="@groupManagement or @workflowManagement"
```

## Design Patterns

- **Page Object Model (POM)** — Each Jira page is a separate class with locators and action methods, organized by category (`admin/`, `board/`, `issue/`, `common/`). UI changes only require updating one file.
- **BDD with Cucumber** — Test scenarios are written in Gherkin, organized into `api/` and `ui/` folders. Readable by non-technical stakeholders.
- **Scenario Context** — A shared context object passes data (project keys, issue keys, role IDs) between step definitions within a scenario.
- **API-Assisted UI Testing** — UI tests use the REST API for fast, reliable test data setup. For workflow transitions, the API handles state changes while Selenium verifies the UI.
- **Unique Test Data** — Names are appended with timestamps to prevent collisions across repeated test runs.
- **Scoped Hooks** — `@After` hooks capture screenshots on failure and close the browser, scoped to relevant tags to avoid side effects.
