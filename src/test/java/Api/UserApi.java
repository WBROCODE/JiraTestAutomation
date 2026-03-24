package Api;


import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.request;

public class UserApi extends BaseApi{
    public UserApi() {
        requestSpec.basePath("/rest/api/2/user");
    }

    public Response createUser(String username, String password, String email, String currentUser, String currentPass) {
        Map<String, Object> body = new HashMap<>();
        body.put("name", username);
        body.put("password", password);
        body.put("emailAddress", email);
        body.put("displayName", username);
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
