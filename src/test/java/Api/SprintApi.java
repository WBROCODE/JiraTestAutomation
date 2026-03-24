package Api;

import io.restassured.response.Response;

import javax.naming.Name;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;

public class SprintApi extends BaseApi{
    public SprintApi() {
        requestSpec.basePath("/rest/agile/1.0/sprint");
    }

    public Response createSprint(String name,
                                 String boardId,
                                 String currentUser, String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name", name);
        body.put("originBoardId", Integer.parseInt(boardId));

        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .body(body)
                .when()
                .post();
        return re;
    }

    public Response activateSprint(Integer sprintId, String sprintName, String boardId,
                                   String currentUser, String currentPass) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

        Calendar cal = Calendar.getInstance();
        String startDate = sdf.format(cal.getTime());

        cal.add(Calendar.DAY_OF_MONTH, 7);
        String endDate = sdf.format(cal.getTime());

        Map<String, Object> body = new HashMap<>();
        body.put("state", "active");
        body.put("name", sprintName);
        body.put("startDate", startDate);
        body.put("endDate", endDate);
        body.put("originBoardId", Integer.parseInt(boardId));

        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .body(body)
                .pathParam("sprintId", sprintId)
                .when()
                .put("{sprintId}");
        return re;
    }

    public Response addIssueToSprint(Integer sprintId,
                                            List<String> issueKeys,
                                     String currentUser, String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("issues", issueKeys);

        Response re = given(requestSpec)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .body(body)
                .pathParam("sprintId", sprintId)
                .when()
                .post("{sprintId}/issue");
        return re;
    }
}
