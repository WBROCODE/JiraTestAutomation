package StepDef;

import Driver.DriverFactory;
import io.cucumber.java.After;

// clean up browser after each scenario to avoid state leaking
public class Hooks {

    @After
    public void tearDown() {
        DriverFactory.teardown();
    }
}
