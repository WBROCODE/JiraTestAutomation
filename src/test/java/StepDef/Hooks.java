package StepDef;

import Driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

// clean up browser after each scenario to avoid state leaking
public class Hooks {

//    @Before("@IssueBlockUnblock")
//    public void ensureFreshBrowserForIssueBlockUnblock() {
//        DriverFactory.teardown();
//    }

    @After
    public void tearDown() {
        DriverFactory.teardown();
    }
}
