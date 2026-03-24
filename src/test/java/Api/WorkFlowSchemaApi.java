package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class WorkFlowSchemaApi extends BaseApi{
    public WorkFlowSchemaApi() {
        requestSpec.basePath("/rest/api/2/workflowscheme");
    }


    public Response createWorkflowScheme(String SchemaName,
                                       String user,
                                       String pass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name",SchemaName);
        body.put("defaultWorkflow", "classic default workflow");

        Response re = given(requestSpec)
                .body(body)
                .auth().preemptive().basic(user, pass)
                .when()
                .post();

        return re;
    }
}
