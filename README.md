mvn clean test -Dcucumber.filter.tags=@env

To run the basic to confirm the selenium webdriver work and restassured could reach the api end point.

Assume the jira address is at "http://localhost:8080", or use system property "baseUrl" to change the jira address

For example "mvn clean test -Dcucumber.filter.tags=@env -DbaseUrl=http://jira:8080"

Admin-only API setup reads `JIRA_ADMIN_USER` and `JIRA_ADMIN_PASS` from a local `.env` file in the project root. Copy `.env.example` to `.env` and fill in your Jira admin credentials before running tests that create users, groups, projects, roles, or permission schemes.

## Test Tags

- `@userManagement` - Login and create user tests
- `@groupManagement` - Group management UI tests (create group, assign user, filter by group)
- `@roleApi` - Role API tests (POST /api/2/role)
- `@projectRoleApi` - Project role API tests (POST/GET /api/2/project, POST/GET /api/2/project/{key}/role/{id})
- `@workflowManagement` - Workflow management UI tests (create workflow, board columns, issue transitions)
- `@groupApi` - Group API tests (POST /api/2/group/user, GET /api/2/group/member, POST /api/2/group)

### Run specific tests

```
mvn clean test -DbaseUrl=http://localhost:8080 -Dcucumber.filter.tags="@groupManagement"
mvn clean test -DbaseUrl=http://localhost:8080 -Dcucumber.filter.tags="@workflowManagement"
mvn clean test -DbaseUrl=http://localhost:8080 -Dcucumber.filter.tags="@roleApi or @projectRoleApi"
```
