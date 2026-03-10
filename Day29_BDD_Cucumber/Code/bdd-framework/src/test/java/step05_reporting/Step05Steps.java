package step05_reporting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Step05Steps {

    @Given("I run report test")
    public void runTest() {
        System.out.println("Executing test for report...");
    }

    @Then("report should generate")
    public void reportGenerate() {
        System.out.println("Report generated");
    }
}