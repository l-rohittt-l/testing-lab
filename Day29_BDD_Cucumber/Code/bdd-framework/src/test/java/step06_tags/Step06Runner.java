package step06_tags;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step06_features",
        glue = "step06_tags",
        tags = "@smoke",
        plugin = {"pretty","html:target/cucumber-report.html"}
)
public class Step06Runner {
}