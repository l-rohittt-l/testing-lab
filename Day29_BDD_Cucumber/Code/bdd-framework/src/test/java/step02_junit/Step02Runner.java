package step02_junit;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step02_features",
        glue = "step02_junit",
        plugin = {"pretty"}
)
public class Step02Runner {
}