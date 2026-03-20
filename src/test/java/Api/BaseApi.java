package Api;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;

public class BaseApi {
    public RequestSpecification requestSpec = given()
            .baseUri(System.getProperty("baseUrl", "http://localhost:8080"))
            .contentType(ContentType.JSON);



    public ResponseSpecification responseSpec = given().then()
            .response()
            .time(Matchers.lessThan(10L), TimeUnit.SECONDS);
}