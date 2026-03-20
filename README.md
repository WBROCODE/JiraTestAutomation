mvn clean test -Dcucumber.filter.tags=@env

To run the basic to confirm the selenium webdriver work and restassured could reach the api end point.

Assume the jira address is at "http://localhost:8080", or use system property "baseUrl" to change the jira address

For example "mvn clean test -Dcucumber.filter.tags=@env -DbaseUrl=http://jira:8080" 