package step05_reporting;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step05_features",
        glue = "step05_reporting",
        plugin = {"pretty","html:target/cucumber-report.html"}
)
public class Step05Runner {
}