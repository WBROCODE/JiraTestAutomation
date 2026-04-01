package StepDef.hooks;

import Driver.ContextInitlizer;
import Driver.ContextInitlizer.IssueTransition;
import Driver.DriverFactory;
import Driver.SenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

// clean up browser after each scenario to avoid state leaking
public class Hooks {

    private SenarioContext context;
    private ContextInitlizer init;

    public Hooks(SenarioContext context) {
        this.context = context;
        this.init = new ContextInitlizer(context);
    }

    // Close the browser after every scenario so UI state does not leak into the next one.
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {

            File src = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            File dest = new File("screenshots/" + scenario.getName() + "_" + timestamp + ".png");

            try {
                FileUtils.copyFile(src, dest);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        DriverFactory.teardown();
    }

    // Seed a regular user for scenarios that need a non-admin account.
    @Before("@RequireRegularUser")
    public void Setup_User(){
        init.InitlizeUser("r_user","pass","TEST@TEST");
    }

    // Seed a standalone group for scenarios that validate group assignment flows.
    @Before("@RequireGroup")
    public void Setup_Group(){
        init.InitlizedGroup("r_group");
    }

    // Create a regular user that already belongs to a group used by filter tests.
    @Before("@RequireGroup")
    public void Setup_UserWithGroup(){
        init.InitlizedGroup("r_user_group");
        init.initlizedUserToExistingGroup("r_user","pass","TEST@TEST","r_user_group");
    }

    // Provision a permission scheme that later hooks and tests can attach to projects.
    @Before("@RequirePermissionScheme")
    public void Setup_PermissionScheme(){
        init.initlizePermissionScheme("r_schema","test");
    }

    // Provision a reusable project role for permission and project-role scenarios.
    @Before("@RequireRole")
    public void Setup_Role(){
        init.InitlizeRole("r_role","test");
    }

    // Build the full mock project environment used by workflow and sprint scenarios.
    @Before("@RequireMockProject")
    public void Setup_Env() {
        init.InitlizeUser("r_user_qa", "pass", "TEST@TEST");
        init.InitlizeUser("r_user_dev", "pass", "TEST@TEST");
        init.InitlizeUser("r_user_lead", "pass", "TEST@TEST");

        init.initlizePermissionScheme("r_schema_minmal","test");

        init.InitlizeRole("r_role_qa", "test");
        init.InitlizeRole("r_role_dev", "test");
        init.InitlizeRole("r_role_lead", "test");

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "BROWSE_PROJECTS", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "BROWSE_PROJECTS", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "BROWSE_PROJECTS", context.get("r_role_lead_id").toString());

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGNABLE_USER", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGNABLE_USER", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGNABLE_USER", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGN_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "CREATE_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "LINK_ISSUES", context.get("r_role_lead_id").toString());

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "TRANSITION_ISSUES", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "TRANSITION_ISSUES", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "TRANSITION_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ADD_COMMENTS", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "EDIT_OWN_COMMENTS", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "DELETE_OWN_COMMENTS", context.get("r_role_dev_id").toString());

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "CLOSE_ISSUES", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "RESOLVE_ISSUES", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "MANAGE_SPRINTS_PERMISSION", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "SCHEDULE_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "EDIT_ISSUES", context.get("r_role_lead_id").toString());

        init.initlizeProject("MOCK","r_mock",context.get("r_user_lead"),context.get("r_schema_minmal_id").toString(),context.get("d_user"),context.get("d_pass"),false);
        String user_qa = context.get("r_user_qa");
        String user_dev = context.get("r_user_dev");
        String user_lead = context.get("r_user_lead");
        init.addUserToProjectWithRole(context.get("r_mock_id").toString(),context.get("r_role_qa_id").toString(), Arrays.asList(user_qa));
        init.addUserToProjectWithRole(context.get("r_mock_id").toString(),context.get("r_role_dev_id").toString(), Arrays.asList(user_dev));
        init.addUserToProjectWithRole(context.get("r_mock_id").toString(),context.get("r_role_lead_id").toString(), Arrays.asList(user_lead));

        init.initializeIssue(context.get("MOCK").toString(), "r_issue_teamlead_task_todo", "Task",context.get("r_user_lead"),context.get("r_user_leadpass"));
        init.initializeIssue(context.get("MOCK").toString(), "r_issue_dev_bug_todo_sum", "Bug",context.get("r_user_lead"),context.get("r_user_leadpass"));
        init.initializeIssue(context.get("MOCK").toString(), "r_issue_qa_task_resolved_sum", "Task",context.get("r_user_lead"),context.get("r_user_leadpass"));

        init.transitionIssue(context.get("r_issue_qa_task_resolved_sum_key").toString(),IssueTransition.RESOLVE_ISSUE,context.get("r_user_dev"),context.get("r_user_devpass"));


        //TODO: did not actually assign the issue to user, will do after issue api is done

        init.initializeSprint("r_mock_sprint",context.get("MOCK"),context.get("r_user_lead"),context.get("r_user_leadpass"));

        init.addIssueToSprint(context.get("r_issue_teamlead_task_todo_key").toString(),context.get("r_mock_sprint"),context.get("r_user_lead"),context.get("r_user_leadpass"));
    }

    @Before("@RequireMockProjectNoSprint")
    public void Setup_NoSprint(){
        init.InitlizeUser("r_user_qa", "pass", "TEST@TEST");
        init.InitlizeUser("r_user_dev", "pass", "TEST@TEST");
        init.InitlizeUser("r_user_lead", "pass", "TEST@TEST");

        init.initlizePermissionScheme("r_schema_minmal","test");

        init.InitlizeRole("r_role_qa", "test");
        init.InitlizeRole("r_role_dev", "test");
        init.InitlizeRole("r_role_lead", "test");

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "BROWSE_PROJECTS", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "BROWSE_PROJECTS", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "BROWSE_PROJECTS", context.get("r_role_lead_id").toString());

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGNABLE_USER", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGNABLE_USER", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGNABLE_USER", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ASSIGN_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "CREATE_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "LINK_ISSUES", context.get("r_role_lead_id").toString());

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "TRANSITION_ISSUES", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "TRANSITION_ISSUES", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "TRANSITION_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "ADD_COMMENTS", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "EDIT_OWN_COMMENTS", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "DELETE_OWN_COMMENTS", context.get("r_role_dev_id").toString());

        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "CLOSE_ISSUES", context.get("r_role_qa_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "RESOLVE_ISSUES", context.get("r_role_dev_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "MANAGE_SPRINTS_PERMISSION", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "SCHEDULE_ISSUES", context.get("r_role_lead_id").toString());
        init.setPermissionScheme(context.get("r_schema_minmal_id").toString(), "EDIT_ISSUES", context.get("r_role_lead_id").toString());

        init.initlizeProject("MOCK","r_mock",context.get("r_user_lead"),context.get("r_schema_minmal_id").toString(),context.get("d_user"),context.get("d_pass"),false);
        String user_qa = context.get("r_user_qa");
        String user_dev = context.get("r_user_dev");
        String user_lead = context.get("r_user_lead");
        init.addUserToProjectWithRole(context.get("r_mock_id").toString(),context.get("r_role_qa_id").toString(), Arrays.asList(user_qa));
        init.addUserToProjectWithRole(context.get("r_mock_id").toString(),context.get("r_role_dev_id").toString(), Arrays.asList(user_dev));
        init.addUserToProjectWithRole(context.get("r_mock_id").toString(),context.get("r_role_lead_id").toString(), Arrays.asList(user_lead));

        init.initializeIssue(context.get("MOCK").toString(), "r_issue_teamlead_task_todo", "Task",context.get("r_user_lead"),context.get("r_user_leadpass"));
        init.initializeIssue(context.get("MOCK").toString(), "r_issue_dev_bug_todo_sum", "Bug",context.get("r_user_lead"),context.get("r_user_leadpass"));
        init.initializeIssue(context.get("MOCK").toString(), "r_issue_dev_bug_todo_sum", "Bug",context.get("r_user_lead"),context.get("r_user_leadpass"));
        init.initializeIssue(context.get("MOCK").toString(), "r_issue_qa_task_resolved_sum", "Task",context.get("r_user_lead"),context.get("r_user_leadpass"));

        init.transitionIssue(context.get("r_issue_qa_task_resolved_sum_id").toString(),IssueTransition.RESOLVE_ISSUE,context.get("r_user_dev"),context.get("r_user_devpass"));
    }

}
