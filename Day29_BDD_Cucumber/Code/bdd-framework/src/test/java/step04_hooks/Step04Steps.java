package step04_hooks;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Step04Steps {

    @Given("test step runs")
    public void stepRuns() {
        System.out.println("Executing test step");
    }

    @Then("test completes")
    public void stepCompletes() {
        System.out.println("Test completed");
    }
}