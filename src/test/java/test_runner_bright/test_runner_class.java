package test_runner_bright;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src/test/resources/Bright_folder"} , 
plugin = {"json:target/cucumber.json"}, // Responsible for generate HTML reports
glue = "test_step_bright")
//tags= {“@Test Scenario name"})
public class test_runner_class extends AbstractTestNGCucumberTests{

}
