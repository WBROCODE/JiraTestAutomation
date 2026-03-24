package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class RoleApi extends BaseApi{
    public RoleApi() {
        requestSpec.basePath("/rest/api/2/role");
    }

    public Response createRole(String roleName, String description,
                               String currentUser, String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name", roleName);
        body.put("description", description);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .post();
        return re;
    }
}
