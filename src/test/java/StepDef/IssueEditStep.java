package StepDef;

import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.IssueDetailPage;
import Page.IssueEditPage;
import Page.NavBar;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;

public class IssueEditStep {
    private final NavBar navBar = new NavBar(DriverFactory.getDriver());
    private final IssueEditPage issueEditPage = new IssueEditPage();
    private final IssueDetailPage issueDetailPage = new IssueDetailPage();
    private final SenarioContext context;

    public IssueEditStep(SenarioContext context) {
        this.context = context;
    }

    @And("I click the arrow to the right of the  Linked Issues input")
    public void clickTheArrowToTheRightOfTheLinkedIssuesInput() {
        issueEditPage.clickLinkedIssues();
    }

    @And("select {string} from the Linked Issues pulldown menu.")
    public void selectIssueFromThePulldownMenu(String linkType) {
        issueEditPage.clickLinkTypeByText(linkType);
    }

    @And("I click the arrow to the right of the Issue input")
    public void clickTheArrowToTheRightOfTheIssueInput() {
        issueEditPage.clickTheArrowOnIssueField();
    }


    @And("select {string} issue from the pulldown menu.")
    public void selectIssue(String issue) {
        String normalizedReference = issue.trim();
        String issueValue = context.get(normalizedReference + "_key");
        if (issueValue == null) {
            issueValue = context.get(normalizedReference);
        }
        if (issueValue == null) {
            issueValue = normalizedReference;
        }

        By locator = issueEditPage.constructIssueLocator(issueValue);
        issueEditPage.clickPulldownItem(locator);
    }

    @And("I click the arrow to the right of the Assignee input")
    public void clickTheArrowToTheRightOfTheAssigneeInput() {
        issueEditPage.clickAssigneeArrow();
    }

    @And("I type {string} in the Assignee input box")
    public void typeInTheAssigneeInputBox(String userKey) {
        issueEditPage.typeAssignee(context.get(userKey));
    }

    @And("choose the {string} user")
    public void chooseTheTestUser(String userKey) {
        String assignee = context.get(userKey);
        context.set("expected_assignee", assignee);
        By locator = issueEditPage.constructAssigneeLocator(assignee);
        issueEditPage.clickPulldownItem(locator);
    }

    @And("click update button")
    public void clickUpdateButton() {
        issueEditPage.clickUpdate();
    }

    @Then("verify the issue is updated.")
    public void verifyTheIssueIsUpdated() {
        issueEditPage.confirmUpdate();
        String expectedAssignee = context.get("expected_assignee");
        if (expectedAssignee != null) {
            Assert.assertEquals(issueDetailPage.getDisplayedAssignee(), expectedAssignee,
                    "Updated issue should show the selected assignee");
        }
    }

    @And("I click edit")
    public void clickEdit(){
        issueDetailPage.clickEdit();
    }

    @And("I type in the issue search box {string}")
    public void iTypeInTheIssueSearchBox(String issueReference) {
        String normalizedReference = issueReference.trim();
        String issueValue = context.get(normalizedReference + "_key");
        if (issueValue == null) {
            issueValue = context.get(normalizedReference);
        }
        if (issueValue == null) {
            issueValue = normalizedReference;
        }
        issueEditPage.searchIssue(issueValue);
    }

    @And("I close the two pop-up dialogs")
    public void closePopUps(){
        issueEditPage.dismissDialogs();
    }
    @When("I add a comment {string}")
    public void addAComment(String comment) {
        issueDetailPage.addComment(comment);
        context.set("latest_comment_text", comment);
    }


    @When("I edit the previous comment to {string}")
    public void editThePreviousCommentTo(String updatedComment) {
        String existingComment = context.get("latest_comment_text");
        Assert.assertNotNull(existingComment, "No previous comment was stored in scenario context");
        issueDetailPage.editComment(existingComment, updatedComment);
        context.set("latest_comment_text", updatedComment);
    }

    @When("I delete the comment {string}")
    public void deleteTheComment(String comment) {
        issueDetailPage.deleteComment(comment);
    }

    @Then("I check {string} exists")
    public void checkCommentExists(String comment) {
        Assert.assertTrue(issueDetailPage.isCommentDisplayed(comment),
                "Expected comment to be visible: " + comment);
    }

    @And("{string} doesn't exist.")
    public void checkCommentDoesNotExist(String comment) {
        Assert.assertTrue(issueDetailPage.isCommentNotDisplayed(comment),
                "Expected comment to be absent: " + comment);
    }

    @And("I check {string} doesn't exist anymore")
    public void checkCommentDoesNotExistAnymore(String comment) {
        Assert.assertTrue(issueDetailPage.isCommentNotDisplayed(comment),
                "Expected comment to be absent: " + comment);
    }

}
