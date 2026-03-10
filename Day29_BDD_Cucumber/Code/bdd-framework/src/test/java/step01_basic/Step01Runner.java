package step01_basic;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step01_features",
        glue = "step01_basic",
        plugin = {"pretty"}
)
public class Step01Runner {
}