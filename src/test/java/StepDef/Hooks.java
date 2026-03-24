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
    public void Setup_User(){
        init.InitlizeUser("r_user","pass","TEST@TEST");
    }

    @Before("@RequirePermissionScheme")
    public void Setup_PermissionScheme(){
        init.initlizePermissionScheme("r_schema","test");
    }

    @Before("@RequireRole")
    public void Setup_Role(){
        init.InitlizeRole("r_role","test");
    }
}
