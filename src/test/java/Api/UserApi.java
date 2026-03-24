package Api;


import Entity.User;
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

    public Response deactivateUser(String username, String currentUser, String currentPass){
        Map<String, Object> body = new HashMap<>();
        body.put("active", false);
        Response re = given(requestSpec)
                .queryParam("username", username)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .put();
        return re;
    }

    public Response userLogin(String username, String password){
        return given(requestSpec)
                .auth()
                .preemptive()
                .basic(username, password)
                .when()
                .get();
    }

    public Response getInactiveUsers(String username, String currentUser, String currentPass){
        return given(requestSpec)
                .queryParam("username", username)
                .queryParam("includeInactive", true)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .get("/search");
    }
}