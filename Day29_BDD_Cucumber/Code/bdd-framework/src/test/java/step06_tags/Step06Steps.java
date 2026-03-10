package step06_tags;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Step06Steps {

    @Given("smoke step runs")
    public void smokeRuns() {
        System.out.println("Smoke test running");
    }

    @Then("smoke completes")
    public void smokeDone() {
        System.out.println("Smoke test done");
    }

    @Given("regression step runs")
    public void regressionRuns() {
        System.out.println("Regression test running");
    }

    @Then("regression completes")
    public void regressionDone() {
        System.out.println("Regression test done");
    }
}