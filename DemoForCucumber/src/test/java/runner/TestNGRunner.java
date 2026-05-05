package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(plugin = {"pretty","html:target/cucumber-reports/Cucumber.html"},
features = "src/test/resources/features/LoginWithDataTable.feature",glue = "com.Definitions")

public class TestNGRunner extends AbstractTestNGCucumberTests{
	
	

}
