package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(plugin="pretty",features="src/test/resources/Features/Login.feature",tags="@ValidCredentials",glue="com.Definitions")

public class JUnitRunner {

}
