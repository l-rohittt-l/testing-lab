package step08_outline;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class Step08Steps {

    int result;

    @Given("I have numbers {int} and {int}")
    public void numbers(int a, int b) {
        result = a + b;
    }

    @Then("result should be {int}")
    public void validate(int expected) {
        Assert.assertEquals(expected, result);
    }
}