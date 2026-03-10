package step08_outline;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step08_features",
        glue = "step08_outline",
        plugin = {"pretty","html:target/cucumber-report.html"}
)
public class Step08Runner {
}