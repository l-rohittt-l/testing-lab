package step03_selenium;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step03_features",
        glue = "step03_selenium",
        plugin = {"pretty"}
)
public class Step03Runner {
}