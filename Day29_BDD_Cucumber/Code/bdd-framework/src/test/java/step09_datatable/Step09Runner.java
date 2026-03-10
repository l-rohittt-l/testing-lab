package step09_datatable;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step09_features",
        glue = "step09_datatable",
        plugin = {"pretty","html:target/cucumber-report.html"}
)
public class Step09Runner {
}