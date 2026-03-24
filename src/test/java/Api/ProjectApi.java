package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class ProjectApi extends BaseApi{
    public ProjectApi() {
        requestSpec.basePath("/rest/api/2/project");
    }

    public Response createProject(String key,
                                  String name,
                                  String lead,
                                  String permissionSchemeId,
                                  String workflowSchemeId,
                                  String currentUser,
                                  String currentPass, boolean useDefaultPermission) {

        Map<String, Object> body = new HashMap<>();
        body.put("key", key);
        body.put("name", name);
        body.put("projectTypeKey", "software");
        body.put("projectTemplateKey", "com.pyxis.greenhopper.jira:gh-scrum-template");
        body.put("lead", lead);
        if (!useDefaultPermission) {
            body.put("permissionScheme", Integer.parseInt(permissionSchemeId));
        }
        body.put("workflowSchemeId", workflowSchemeId);

        Response re = given(requestSpec)
                    .body(body)
                    .auth()
                    .preemptive()
                    .basic(currentUser, currentPass)
                    .when()
                    .post();
        return re;
    }

    public Response addUserToRole(String projectKey,
                                  String roleId,
                                  List<String> users,
                                  String currentUser,
                                  String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("user", users);

        Response re =  given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("projectKey", projectKey)
                .pathParam("roleId", roleId)
                .when()
                .post("/{projectKey}/role/{roleId}");
        return re;
    }

    public Response getUsersInRole(String projectKey,
                                   String roleId,
                                   String currentUser,
                                   String currentPass) {

        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("projectKey", projectKey)
                .pathParam("roleId", roleId)
                .when()
                .get("/{projectKey}/role/{roleId}");
        return re;
    }
}
