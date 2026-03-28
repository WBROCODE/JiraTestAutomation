package StepDef;

import Driver.DriverFactory;
import Driver.SenarioContext;
import Page.IssueDetailPage;
import Page.IssueEditPage;
import Page.NavBar;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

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
        issueEditPage.typeLinkedIssue(context.get(issue+"_key"));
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
        issueEditPage.clickTheAssignee(context.get(userKey));
    }

    @And("click update button")
    public void clickUpdateButton() {
        issueEditPage.clickUpdate();
    }

    @Then("verify the issue is updated.")
    public void verifyTheIssueIsUpdated() {
        issueEditPage.confirmUpdate();
    }

}
