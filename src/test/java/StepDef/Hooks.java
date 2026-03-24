package StepDef;

import Driver.DriverFactory;
import io.cucumber.java.After;

// clean up browser after each scenario to avoid state leaking
public class Hooks {

    @After("@groupManagement or @workflowManagement")
    public void tearDown() {
        DriverFactory.teardown();
    }
}
