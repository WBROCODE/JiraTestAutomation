package StepDef;

import Driver.ContextInitlizer;
import Driver.DriverFactory;
import Driver.SenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

// clean up browser after each scenario to avoid state leaking
public class Hooks {
    private SenarioContext context;
    private ContextInitlizer init;

    public Hooks(SenarioContext context) {
        this.context = context;
        this.init = new ContextInitlizer(context);
    }

    @After()
    public void tearDown() {
        DriverFactory.teardown();
    }

    @Before("@RequireRegularUser")
    public void Setup(){
        init.InitlizeUser("r_user","pass","TEST@TEST");
    }
}
