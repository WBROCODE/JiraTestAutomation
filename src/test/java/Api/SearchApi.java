package Api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class SearchApi extends BaseApi{
    public SearchApi() {
        requestSpec.basePath("/rest/api/2/search");
    }

    public Response search(String jql,String currentUser, String currentPass, int page) {
        int startAt = page * 10;
        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .queryParam("jql", jql)
                .queryParam("startAt",startAt)
                .queryParam("maxResults", 10)
                .when()
                .get();


        return re;
    }

}
