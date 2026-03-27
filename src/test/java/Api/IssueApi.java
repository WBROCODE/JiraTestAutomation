package Api;

import io.restassured.response.Response;
import io.restassured.http.ContentType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
        return createIssue(projectKey, summary, issueType, null, currentUser, currentPass);
    }

    public Response createIssue(String projectKey,
                                String summary,
                                String issueType,
                                String priority,
                                String currentUser, String currentPass) {

        Map<String, Object> project = new HashMap<>();
        project.put("key", projectKey);

        Map<String, Object> issueTypeMap = new HashMap<>();
        issueTypeMap.put("name", issueType);

        Map<String, Object> fields = new HashMap<>();
        fields.put("project", project);
        fields.put("summary", summary);
        fields.put("issuetype", issueTypeMap);

        if (priority != null && !priority.trim().isEmpty()) {
            Map<String, Object> priorityMap = new HashMap<>();
            priorityMap.put("name", priority);
            fields.put("priority", priorityMap);
        }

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

    public Response assignIssue(String issueKey,
                                String assigneeName,
                                String currentUser,
                                String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name", assigneeName);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .when()
                .put("/{key}/assignee");
        return re;
    }

    public Response linkIssue(String issueKey,
                              String relation,
                              String linkedIssueKey,
                              String currentUser,
                              String currentPass) {

        Map<String, Object> type = new HashMap<>();
        type.put("name", "Blocks");

        Map<String, Object> currentIssue = new HashMap<>();
        currentIssue.put("key", issueKey);

        Map<String, Object> linkedIssue = new HashMap<>();
        linkedIssue.put("key", linkedIssueKey);

        Map<String, Object> body = new HashMap<>();
        body.put("type", type);

        if ("blocks".equalsIgnoreCase(relation)) {
            body.put("inwardIssue", currentIssue);
            body.put("outwardIssue", linkedIssue);
        } else if ("is blocked by".equalsIgnoreCase(relation)) {
            body.put("outwardIssue", currentIssue);
            body.put("inwardIssue", linkedIssue);
        } else {
            throw new IllegalArgumentException("Unsupported issue link relation: " + relation);
        }

        Response re = given()
                .baseUri(System.getProperty("baseUrl", "http://localhost:8080"))
                .contentType(ContentType.JSON)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .post("/rest/api/2/issueLink");
        return re;
    }

    public Response getComments(String issueKey,
                                String currentUser,
                                String currentPass) {
        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .when()
                .get("/{key}/comment");
        return re;
    }

    public Response addComment(String issueKey,
                               String commentBody,
                               String currentUser,
                               String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("body", commentBody);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .when()
                .post("/{key}/comment");
        return re;
    }

    public Response updateComment(String issueKey,
                                  String commentId,
                                  String commentBody,
                                  String currentUser,
                                  String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("body", commentBody);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("key", issueKey)
                .pathParam("id", commentId)
                .when()
                .put("/{key}/comment/{id}");
        return re;
    }

    public List<String> getLinkedIssueKeysByRelation(String issueKey,
                                                     String relation,
                                                     String currentUser,
                                                     String currentPass) {
        Response re = getIssue(issueKey, currentUser, currentPass);

        List<Map<String, Object>> issueLinks = re.jsonPath().getList("fields.issuelinks");
        List<String> linkedIssueKeys = new ArrayList<>();

        if (issueLinks == null) {
            return linkedIssueKeys;
        }

        for (Map<String, Object> issueLink : issueLinks) {
            Map<String, Object> type = (Map<String, Object>) issueLink.get("type");
            String outward = type.get("outward").toString();
            String inward = type.get("inward").toString();

            if (relation.equalsIgnoreCase(outward) && issueLink.get("outwardIssue") != null) {
                Map<String, Object> outwardIssue = (Map<String, Object>) issueLink.get("outwardIssue");
                linkedIssueKeys.add(outwardIssue.get("key").toString());
            }

            if (relation.equalsIgnoreCase(inward) && issueLink.get("inwardIssue") != null) {
                Map<String, Object> inwardIssue = (Map<String, Object>) issueLink.get("inwardIssue");
                linkedIssueKeys.add(inwardIssue.get("key").toString());
            }
        }

        return linkedIssueKeys;
    }

}
