package step04_hooks;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/step04_features",
        glue = "step04_hooks",
        plugin = {"pretty"}
)
public class Step04Runner {
}