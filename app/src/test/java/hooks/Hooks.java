package hooks;

import io.cucumber.java.After;
import org.apiguardian.api.API;

public class Hooks {

    @After
    public void afterScenario() {

        System.out.println("Running cleanup after Scenario");
    }
}
