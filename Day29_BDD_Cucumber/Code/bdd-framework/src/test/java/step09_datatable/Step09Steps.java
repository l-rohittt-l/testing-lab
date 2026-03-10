package step09_datatable;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

import java.util.List;
import java.util.Map;

public class Step09Steps {

    @Given("I enter following user details")
    public void enterData(DataTable table) {

        List<Map<String,String>> data = table.asMaps(String.class, String.class);

        for (Map<String,String> row : data) {
            System.out.println("Name: " + row.get("name"));
            System.out.println("Age: " + row.get("age"));
            System.out.println("City: " + row.get("city"));
            System.out.println("------------");
        }
    }
}