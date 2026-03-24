package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class IssueApi extends BaseApi{
    public IssueApi() {
        requestSpec.basePath("/rest/api/2/issue");
    }

    public Response createIssue(String projectKey,
                                String summary,
                                String issueType,
                                String currentUser, String currentPass) {

        Map<String, Object> project = new HashMap<>();
        project.put("key", projectKey);

        Map<String, Object> issueTypeMap = new HashMap<>();
        issueTypeMap.put("name", issueType);

        Map<String, Object> fields = new HashMap<>();
        fields.put("project", project);
        fields.put("summary", summary);
        fields.put("issuetype", issueTypeMap);

        Map<String, Object> body = new HashMap<>();
        body.put("fields", fields);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .post();
        return re;
    }


    public Response getIssue(String issueKey,
                             String currentUser, String currentPass) {
        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .when()
                .get("/{key}");
        return re;
    }

    public Response getTransitions(String issueKey,
                                   String currentUser, String currentPass) {

        Response re =  given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .when()
                .get("/{key}/transitions");
        return re;
    }


    public Response transitionIssue(String issueKey,
                                    String transitionId,
                                    String currentUser, String currentPass) {

        Map<String, Object> transition = new HashMap<>();
        transition.put("id", transitionId);

        Map<String, Object> body = new HashMap<>();
        body.put("transition", transition);

        Response re =  given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .when()
                .post("/{key}/transitions");
        return re;
    }

}
