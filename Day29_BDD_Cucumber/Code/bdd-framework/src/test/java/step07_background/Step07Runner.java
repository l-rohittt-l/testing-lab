package step07_background;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step07_features",
        glue = "step07_background",
        plugin = {"pretty","html:target/cucumber-report.html"}
)
public class Step07Runner {
}