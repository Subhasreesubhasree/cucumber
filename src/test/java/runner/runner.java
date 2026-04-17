package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/java/feature/feature.feature",
	    glue = "stepdefinition",
	    plugin = {"pretty", "html:target/report.html"},
	    monochrome = true
	)
public class runner extends AbstractTestNGCucumberTests {

}
