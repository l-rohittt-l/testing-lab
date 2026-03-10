package step01_basic;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Step01Steps {

    @Given("I open test page")
    public void openTestPage() {
        System.out.println("Opening test page...");
    }

    @Then("I print success message")
    public void printMessage() {
        System.out.println("STEP01 SUCCESS — Framework Working");
    }
}