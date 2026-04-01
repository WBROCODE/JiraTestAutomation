package Driver;

import Api.BoardApi;
import Api.GroupApi;
import Api.IssueApi;
import Api.PermissionSchemeApi;
import Api.ProjectApi;
import Api.RoleApi;
import Api.SprintApi;
import Api.UserApi;
import Api.WorkFlowSchemaApi;

import Api.*;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ContextInitlizer {
    private SenarioContext cont;
    private UserApi Uapi;
    private GroupApi Gapi;
    private RoleApi Rapi;
    private PermissionSchemeApi Papi;
    private ProjectApi Prapi;
    private WorkFlowSchemaApi Wapi;
    private IssueApi Iapi;
    private BoardApi Bapi;
    private SprintApi Sapi;

    // Build the helper with a shared scenario context and the API clients it uses.
    public ContextInitlizer(SenarioContext cont){
        this.cont = cont;
        this.Uapi = new UserApi();
        this.Gapi = new GroupApi();
        this.Rapi = new RoleApi();
        this.Papi = new PermissionSchemeApi();
        this.Prapi = new ProjectApi();
        this.Wapi = new WorkFlowSchemaApi();
        this.Iapi = new IssueApi();
        this.Bapi = new BoardApi();
        this.Sapi = new SprintApi();
    }

    //Create a user in the context with key value pair as name:timestampped_password and name_password:password
    public void InitlizeUser(String name,String password, String email){
        InitlizeUser(name,password,email,cont.get("d_user"),cont.get("d_pass"));
    }

    //Overloaded method for case not using  the default admin account
    public void InitlizeUser(String name,String password, String email,String current_user,String current_pass){
        String timestamped_username = name + (System.currentTimeMillis() % 100000);
        System.out.println("Attempt initlize user");
        Response re = Uapi.createUser(timestamped_username,password,email,current_user,current_pass);
        System.out.println(re.asPrettyString());
        cont.set("lastRes", re);
        cont.set(name,timestamped_username);
        cont.set(name+"pass",password);
        System.out.println("Initialized user with "+timestamped_username + "and password " + password + " in senario context");
    }

    // Deactivate an existing user and store the API response in scenario context.
    public void setUser(String name, String current_user,String current_pass){
        System.out.println("Attempt update user");
        Response re = Uapi.deactivateUser(name,current_user,current_pass);
        System.out.println(re.asPrettyString());
        cont.set("lastRes", re);
    }

    // Attempt a login for the supplied user and save the response for later assertions.
    public void userLogin(String name, String password){
        System.out.println("Attempt login user");
        Response re = Uapi.userLogin(name,password);
        System.out.println(re.asPrettyString());
        cont.set("lastRes", re);
    }

    // Query inactive users matching the supplied name and save the response in context.
    public void getInactiveUsers(String name, String current_user,String current_pass){
        System.out.println("Attempt get user");
        Response re = Uapi.getInactiveUsers(name,current_user,current_pass);
        System.out.println(re.asPrettyString());
        cont.set("lastRes", re);
    }

    // Create a group with default admin credentials and save its generated name in context.
    public void InitlizedGroup(String groupName){
        InitlizedGroup(groupName,cont.get("d_user"),cont.get("d_pass"));
    }

    // Create a group with explicit credentials and save its generated name in context.
    public void InitlizedGroup(String groupName, String currentUser,String currentPass){
        String timestamped_groupName = groupName + (System.currentTimeMillis() % 100000);
        System.out.println("Attempt initltize group");
        Response re = Gapi.createGroup(timestamped_groupName,currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        cont.set(groupName,timestamped_groupName);
        System.out.println("Initialized group with "+timestamped_groupName + " in senario context");
    }


    // Create a user and add that generated user to an existing generated group.
    public void initlizedUserToExistingGroup(String name,String password, String email, String groupName){
        initlizedUserToExistingGroup(name,password,email,groupName,cont.get("d_user"),cont.get("d_pass"));
    }

    // Create a user, then add it to a context-backed group using explicit credentials.
    public void initlizedUserToExistingGroup(String name,String password, String email, String groupName,String currentUser,String currentPass ){
        System.out.println("Attempt to add " + name +" to " + groupName);
        InitlizeUser(name,password,email);
        Response re = Gapi.addUserToGroup(cont.get(name),cont.get(groupName),currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        System.out.println("Sucess add " + cont.get(name) + " to " + cont.get(groupName));
    }

    // Create a role with default admin credentials and store both its name and id in context.
    public void InitlizeRole(String name, String des){
        InitlizeRole(name,des,cont.get("d_user"),cont.get("d_pass"));
    }

    //Access the role id with context.get("name_id")
    public void InitlizeRole(String name, String des, String currentUser,String currentPass){
        String timestamped_name = name + (System.currentTimeMillis() % 100000);
        System.out.println("Attempt to inilize role " + timestamped_name);
        Response re = Rapi.createRole(timestamped_name,des,currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(200);
        int roleId = re.jsonPath().getInt("id");
        cont.set(name,timestamped_name);
        cont.set(name+"_id", roleId);
        System.out.println("Sucess add role " + timestamped_name + " with id of " + roleId);
    }

    // Create a permission scheme with default admin credentials and store it in context.
    public void initlizePermissionScheme(String name, String des){
        initlizePermissionScheme(name,des,cont.get("d_user"),cont.get("d_pass"));
    }

    // Create a permission scheme with explicit credentials and store its name and id in context.
    public void initlizePermissionScheme(String name, String des, String currentUser,String currentPass){
        String timestamped_name = name + (System.currentTimeMillis() % 100000);
        System.out.println("Attempt to Create PermissionSchema " + timestamped_name);
        Response re = Papi.createScheme(timestamped_name,currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        int SchemeId = re.jsonPath().getInt("id");
        cont.set(name,timestamped_name);
        cont.set(name+"_id", SchemeId);
        System.out.println("Sucess add scheme " + timestamped_name + " with id of " + SchemeId);
    }

    // Grant a permission to a role within a scheme using default admin credentials.
    public void setPermissionScheme(String schemeId, String permission, String roleId){
        setPermissionScheme(schemeId,permission,roleId,cont.get("d_user"),cont.get("d_pass"));
    }

    //An example of permission is "CREATE_ISSUES"
    public void setPermissionScheme(String schemeId, String permission, String roleId, String currentUser, String currentPass){
        System.out.println("Attempt to Give Role " + roleId + " Permession of " + permission + " in scheme" + schemeId);
        Response re = Papi.addPermissionToScheme(schemeId,permission,roleId,currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        System.out.println("Permession granted");
    }

    // Create a project that uses an existing permission scheme with the default admin account.
    public void initlizeProject(String key,
                                String name,
                                String permissionSchemeId)
    {
        initlizeProject(key,name,cont.get("d_user"),permissionSchemeId,cont.get("d_user"),cont.get("d_pass"),false);
    }

    // Create a project with the default permission configuration.
    public void initlizeProject(String key,
                                String name)
    {
        initlizeProject(key,name,cont.get("d_user"),"Default",cont.get("d_user"),cont.get("d_pass"),true);
    }

    // Create a workflow scheme and project, then store the generated keys and ids in context.
    public void initlizeProject(String key,
                                String name,
                                String lead,
                                String permissionSchemeId,
                                String currentUser,
                                String currentPass,Boolean defaultPermession){
        String timestamped_name = name+ (System.currentTimeMillis() % 100000);
        Response re = Wapi.createWorkflowScheme(timestamped_name+"schema",currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        int workflowSchemeId = re.jsonPath().getInt("id");
        System.out.println("Attempt to create project with key "+ key +
                        " name " + name +
                        " lead " + lead +
                        " permissionSchemeId " + permissionSchemeId +
                        " schema id " + workflowSchemeId
        );
        String timestamped_key = key+ (System.currentTimeMillis() % 100000);
        re = Prapi.createProject(timestamped_key,timestamped_name,lead,permissionSchemeId,
                Integer.valueOf(workflowSchemeId).toString(),currentUser,currentPass,defaultPermession);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        int ProjectId = re.jsonPath().getInt("id");
        cont.set(key,timestamped_key);
        cont.set(name,timestamped_name);
        cont.set(name+"_id",ProjectId);
        System.out.println("Project created with id " + ProjectId);

    }


    // Add users to a project role using default admin credentials.
    public void addUserToProjectWithRole(String projectKey,
                                         String roleId,
                                         List<String> users){
        addUserToProjectWithRole(projectKey, roleId, users, cont.get("d_user"),cont.get("d_pass"));
    }

    // Add the supplied users to a project role with explicit credentials.
    public void addUserToProjectWithRole(String projectKey,
                                         String roleId,
                                         List<String> users,
                                         String currentUser,
                                         String currentPass){
        System.out.println("Attempt to add user "+ users +
                " to project " + projectKey +
                " with role id of " + roleId
        );
        Response re = Prapi.addUserToRole(projectKey,roleId,users,currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(200);
        System.out.println("Add user success");
    }

    public void initializeIssue(String projectKey,
                                String summary,
                                String issueType) {
        initializeIssue(projectKey, summary, issueType, cont.get("d_user"), cont.get("d_pass"));
    }

    //Please use unique summary, and IssueId is accessible in context with summary string
    public void initializeIssue(String projectKey,
                                String summary,
                                String issueType,
                                String currentUser,
                                String currentPass) {

        System.out.println("Attempt to create issue in project " + projectKey +
                " with summary: " + summary +
                " and issue type: " + issueType
        );

        Response re = Iapi.createIssue(projectKey, summary, issueType, currentUser, currentPass);

        System.out.println(re.asPrettyString());
        re.then().statusCode(201);
        int issueId = re.jsonPath().getInt("id");
        String issueKey = re.jsonPath().getString("key");

        cont.set(summary + "_id", issueId);
        cont.set(summary + "_key", issueKey);
        System.out.println("Create issue success");
    }

    // Transition an issue using the default admin credentials.
    public void transitionIssue(String issueKey,
                                IssueTransition transitionName) {

        transitionIssue(issueKey,
                transitionName,
                cont.get("d_user"),
                cont.get("d_pass"));
    }

    // Look up a transition id by name, then apply that transition to the issue.
    public void transitionIssue(String issueKey,
                                IssueTransition transitionName,
                                String currentUser,
                                String currentPass) {

        System.out.println("Attempt to transition issue " + issueKey +
                " to status: " + transitionName);

        Response getRes = Iapi.getTransitions(issueKey, currentUser, currentPass);

        List<Map<String, Object>> transitions =
                getRes.jsonPath().getList("transitions");
        System.out.println(getRes.asPrettyString());
        String transitionId = null;

        for (Map<String, Object> t : transitions) {
            String name = (String) t.get("name");
            if (transitionName.getName().equalsIgnoreCase(name)) {
                transitionId = (String) t.get("id");
                break;
            }
        }

        if (transitionId == null) {
            throw new RuntimeException("Transition not found: " + transitionName +
                    " available: " + transitions);
        }

        Response re = Iapi.transitionIssue(issueKey, transitionId, currentUser, currentPass);

        System.out.println(re.asPrettyString());
        re.then().statusCode(204);
        System.out.println("Transition success");
    }

    // Create and activate a sprint for the project using default admin credentials.
    public void initializeSprint(String sprintName,
                                 String projectkey) {

        initializeSprint(sprintName,
                projectkey,
                cont.get("d_user"),
                cont.get("d_pass"));
    }

    // Find the project's board, create a sprint on it, and activate the sprint window.
    public void initializeSprint(String sprintName,
                                 String projectkey,
                                 String currentUser, String currentPass) {

        Response re = Bapi.getBoardIdByProject(projectkey,currentUser,currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(200);
        List<Map<String, Object>> boards =
                re.jsonPath().getList("values");
        String boardId = boards.get(0).get("id").toString();
        System.out.println("Creating sprint: " + sprintName);

        re = Sapi.createSprint(sprintName, boardId, currentUser, currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(201);

        Integer sprintId = re.jsonPath().getInt("id");
        cont.set(sprintName, sprintId);

        System.out.println("Sprint created: " + sprintId);

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        java.util.Calendar cal = java.util.Calendar.getInstance();
        String startDate = sdf.format(cal.getTime());

        cal.add(java.util.Calendar.DAY_OF_MONTH, 7);
        String endDate = sdf.format(cal.getTime());

        cont.set(sprintName + "_startDate", startDate);
        cont.set(sprintName + "_endDate", endDate);

        re = Sapi.activateSprint(sprintId,
                sprintName,
                boardId,
                startDate,
                endDate,
                currentUser,
                currentPass);
        System.out.println(re.asPrettyString());
        re.then().statusCode(200);

        System.out.println("Sprint activated");
    }

    // Add an issue to a sprint using default admin credentials.
    public void addIssueToSprint(String issueKey,Integer sprintId) {

        addIssueToSprint(issueKey,
                sprintId,
                cont.get("d_user"),
                cont.get("d_pass"));
    }

    // Add the supplied issue key to the target sprint with explicit credentials.
    public void addIssueToSprint(String issueKey,
                                 Integer sprintId,
                                 String user,
                                 String pass) {

        System.out.println("Attempt to add issue " + issueKey +
                " to sprint " + sprintId);

        List<String> issues = new ArrayList<>();
        issues.add(issueKey);

        Response res = Sapi.addIssueToSprint(
                sprintId,
                issues,
                user,
                pass
        );

        System.out.println(res.asPrettyString());

        res.then().statusCode(204);

        System.out.println("Add issue to sprint success");
    }


    public enum IssueTransition {

        START_PROGRESS("Start Progress"),
        RESOLVE_ISSUE("Resolve Issue"),
        CLOSE_ISSUE("Close Issue"),

        STOP_PROGRESS("Stop Progress"),

        REOPEN_ISSUE("Reopen Issue");

        private final String name;

        IssueTransition(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}
