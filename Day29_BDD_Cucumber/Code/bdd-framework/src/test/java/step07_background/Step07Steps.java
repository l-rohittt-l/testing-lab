package step07_background;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Step07Steps {

    @Given("common setup runs")
    public void setup() {
        System.out.println("Common setup executed");
    }

    @Then("first test executes")
    public void firstTest() {
        System.out.println("First scenario executed");
    }

    @Then("second test executes")
    public void secondTest() {
        System.out.println("Second scenario executed");
    }
}