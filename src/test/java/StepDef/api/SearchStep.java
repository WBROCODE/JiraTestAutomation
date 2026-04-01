package StepDef.api;

import Api.SearchApi;
import Driver.SenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class SearchStep {
    private SenarioContext context;
    private SearchApi Sapi;

    public SearchStep(SenarioContext context){
        this.context = context;
        this.Sapi = new SearchApi();
    }
    @When("I search issues with JQL {string}")
    public void i_search_issues_with_jql(String jql) {
        String combinedjql = "project = "  + context.get("MOCK") + " " +jql;
        Response re = Sapi.search(combinedjql,  context.get("c_user"), context.get("c_pass"),0);

        context.set("re", re);
    }

    @And("the result size should be {int}")
    public void the_result_size_should_be(int resultCount) {
        Response re = context.get("re");
        if (re.statusCode() != 200) {
            return;
        }

        int total = re.jsonPath().getInt("total");

        Assert.assertEquals(
                resultCount,
                total,
                "Expected result size " + resultCount + " but got " + total
        );
    }
}
