package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class PermissionSchemeApi extends BaseApi{
    public PermissionSchemeApi() {
        requestSpec.basePath("/rest/api/2/permissionscheme");
    }

    public Response createScheme(String name, String currentUser, String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name", name);
        body.put("description", "test");

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .post();
        return re;
    }

    public Response addPermissionToScheme(String schemeId, String permission, String roleId, String currentUser, String currentPass) {

        Map<String, Object> holder = new HashMap<>();
        holder.put("type", "projectRole");
        holder.put("parameter", roleId);

        Map<String, Object> body = new HashMap<>();
        body.put("permission", permission);
        body.put("holder", holder);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("id", schemeId)
                .when()
                .post("/{id}/permission");
        return re;
    }

}
