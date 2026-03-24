package Api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BoardApi extends BaseApi{
    public BoardApi() {
        requestSpec.basePath("/rest/agile/1.0/board");
    }

    public Response getBoardIdByProject(String projectkey,
                                       String currentUser,String currentPass) {

        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .queryParam("projectKeyOrId", projectkey)
                .when()
                .get();

        return re;
    }
}
