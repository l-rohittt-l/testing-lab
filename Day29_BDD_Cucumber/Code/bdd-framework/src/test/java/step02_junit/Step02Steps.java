package step02_junit;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class Step02Steps {

    int result;

    @Given("I perform junit test")
    public void performTest() {
        result = 2 + 3;
    }

    @Then("I validate result")
    public void validateResult() {
        Assert.assertEquals(5, result);
    }
}