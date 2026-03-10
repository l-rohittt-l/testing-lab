package tests;

import org.testng.annotations.Test;
import utils.ConfigReader;

public class ConfigTest {

@Test
public void testConfig() {

String source =
ConfigReader.getProperty("datasource");

System.out.println(source);

}

}