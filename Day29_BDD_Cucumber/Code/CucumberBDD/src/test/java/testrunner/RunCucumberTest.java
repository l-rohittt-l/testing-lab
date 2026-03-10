//package testrunner;
//
//import org.junit.platform.suite.api.*;
//
//import static io.cucumber.junit.platform.engine.Constants.*;
//
//@Suite
//@SelectClasspathResource("features")
//@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions")
//@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
//        value = "pretty, html:target/cucumber-report.html")
//public class RunCucumberTest {
//}

package testrunner;

import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-report.html")

public class RunCucumberTest {
}