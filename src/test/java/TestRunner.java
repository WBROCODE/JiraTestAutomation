import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "classpath:features",
        glue = "StepDef",
//        tags = "@userManagement", // login and create user test
//         tags = "@groupManagement", // group management UI test (create group, assign user, filter by group)
//         tags = "@roleApi", // role API test (POST /api/2/role)
//         tags = "@projectRoleApi", // project role API test (POST/GET project role)
//         tags = "@workflowManagement", // workflow UI test (create workflow, board columns, issue transitions)
//        tags = "@CreateIssue or @IssueAssign or @IssueBlockUnblock or @IssueListForDev or @IssueComment",
        tags = "@CreateIssueApi or @IssueAssignApi or @IssueBlockUnblockApi or @IssueListForDevApi or @IssueCommentApi",
        plugin = {"pretty"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider
    public Object[][] scenarios(){
        return super.scenarios();
    }
}
