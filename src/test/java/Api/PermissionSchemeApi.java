package Api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class PermissionSchemeApi extends BaseApi{
    public PermissionSchemeApi() {
        requestSpec.basePath("/rest/api/2/permissionscheme");
    }

    public Response createScheme(String name, String currentUser, String currentPass) {

        Map<String, Object> body = new HashMap<>();
        body.put("name", name);
        body.put("description", "test");

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .when()
                .post();
        return re;
    }

    public Response addPermissionToScheme(String schemeId, String permission, String roleId, String currentUser, String currentPass) {

        Map<String, Object> holder = new HashMap<>();
        holder.put("type", "projectRole");
        holder.put("parameter", roleId);

        Map<String, Object> body = new HashMap<>();
        body.put("permission", permission);
        body.put("holder", holder);

        Response re = given(requestSpec)
                .body(body)
                .auth()
                .preemptive()
                .basic(currentUser, currentPass)
                .pathParam("id", schemeId)
                .when()
                .post("/{id}/permission");
        return re;
    }

    public enum PermissionCapability {

        A4J_PERM_IMPERSONATE_ACTOR_GLOBAL("A4J_PERM_IMPERSONATE_ACTOR_GLOBAL"),
        A4J_PERM_IMPERSONATE_ACTOR_PROJECT("A4J_PERM_IMPERSONATE_ACTOR_PROJECT"),

        ADD_COMMENTS("ADD_COMMENTS"),
        ADMINISTER("ADMINISTER"),
        ADMINISTER_PROJECTS("ADMINISTER_PROJECTS"),
        ARCHIVE_ISSUES("ARCHIVE_ISSUES"),
        ASSIGNABLE_USER("ASSIGNABLE_USER"),
        ASSIGN_ISSUES("ASSIGN_ISSUES"),
        BROWSE_ARCHIVE("BROWSE_ARCHIVE"),
        BROWSE_PROJECTS("BROWSE_PROJECTS"),
        BULK_CHANGE("BULK_CHANGE"),
        CLOSE_ISSUES("CLOSE_ISSUES"),
        CREATE_ATTACHMENTS("CREATE_ATTACHMENTS"),
        CREATE_ISSUES("CREATE_ISSUES"),
        CREATE_SHARED_OBJECTS("CREATE_SHARED_OBJECTS"),

        DELETE_ALL_ATTACHMENTS("DELETE_ALL_ATTACHMENTS"),
        DELETE_ALL_COMMENTS("DELETE_ALL_COMMENTS"),
        DELETE_ALL_WORKLOGS("DELETE_ALL_WORKLOGS"),
        DELETE_ISSUES("DELETE_ISSUES"),
        DELETE_OWN_ATTACHMENTS("DELETE_OWN_ATTACHMENTS"),
        DELETE_OWN_COMMENTS("DELETE_OWN_COMMENTS"),
        DELETE_OWN_WORKLOGS("DELETE_OWN_WORKLOGS"),

        EDIT_ALL_COMMENTS("EDIT_ALL_COMMENTS"),
        EDIT_ALL_WORKLOGS("EDIT_ALL_WORKLOGS"),
        EDIT_ISSUES("EDIT_ISSUES"),
        EDIT_OWN_COMMENTS("EDIT_OWN_COMMENTS"),
        EDIT_OWN_WORKLOGS("EDIT_OWN_WORKLOGS"),

        EDIT_SPRINT_NAME_AND_GOAL_PERMISSION("EDIT_SPRINT_NAME_AND_GOAL_PERMISSION"),

        GLOBAL_BROWSE_ARCHIVE("GLOBAL_BROWSE_ARCHIVE"),

        LINK_ISSUES("LINK_ISSUES"),

        MANAGE_GROUP_FILTER_SUBSCRIPTIONS("MANAGE_GROUP_FILTER_SUBSCRIPTIONS"),
        MANAGE_SPRINTS_PERMISSION("MANAGE_SPRINTS_PERMISSION"),
        MANAGE_WATCHERS("MANAGE_WATCHERS"),
        MODIFY_REPORTER("MODIFY_REPORTER"),
        MOVE_ISSUES("MOVE_ISSUES"),

        RESOLVE_ISSUES("RESOLVE_ISSUES"),
        RESTORE_ISSUES("RESTORE_ISSUES"),

        SCHEDULE_ISSUES("SCHEDULE_ISSUES"),
        SET_ISSUE_SECURITY("SET_ISSUE_SECURITY"),
        START_STOP_SPRINTS_PERMISSION("START_STOP_SPRINTS_PERMISSION"),
        SYSTEM_ADMIN("SYSTEM_ADMIN"),

        TRANSITION_ISSUES("TRANSITION_ISSUES"),

        USER_PICKER("USER_PICKER"),

        VIEW_DEV_TOOLS("VIEW_DEV_TOOLS"),
        VIEW_READONLY_WORKFLOW("VIEW_READONLY_WORKFLOW"),
        VIEW_VOTERS_AND_WATCHERS("VIEW_VOTERS_AND_WATCHERS"),

        WORK_ON_ISSUES("WORK_ON_ISSUES");

        private final String key;

        PermissionCapability(String key) {
            this.key = key;
        }

        public String getKey() {
            return key;
        }

        public static PermissionCapability from(String value) {
            for (PermissionCapability p : values()) {
                if (p.key.equalsIgnoreCase(value)) {
                    return p;
                }
            }
            throw new IllegalArgumentException("Invalid permission: " + value);
        }
    }
}
