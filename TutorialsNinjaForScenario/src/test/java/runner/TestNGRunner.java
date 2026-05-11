package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(plugin = {"pretty","html:target/cucumber-reports/Cucumber.html","rerun:target/failed_scenarios.txt"},
//features = "src/test/resources/features/Cart.feature",
features = {"@target/failed_scenarios.txt"},
glue = "com.Definitions")

public class TestNGRunner extends AbstractTestNGCucumberTests{
	
	

}
