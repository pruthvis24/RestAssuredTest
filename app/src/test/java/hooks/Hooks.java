package hooks;

import io.cucumber.java.After;
import org.apiguardian.api.API;

public class Hooks {

    @After
    public void afterScenario() {

        System.out.println("Cleanup after Scenario");
//TODO: Call call API to delete Items added
    }
}
