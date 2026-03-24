package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class GroupApi extends BaseApi{
    public GroupApi() {
        requestSpec.basePath("/rest/api/2/group");
    }
    public Response createGroup(String groupName, String currentUser,String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name", groupName);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .post();
        return re;
    }

    // add user to group
    public Response addUserToGroup(String username, String groupName, String currentUser,String currentPass) {
        Map<String, Object> body = new HashMap<>();
        body.put("name", username);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .queryParam("groupname", groupName)
                .when()
                .post("/user");
        return re;
    }
}
