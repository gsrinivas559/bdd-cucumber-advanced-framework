package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features", glue="stepDefinitions", 
monochrome=true, tags="@OffersPage or @PlaceOrder", 
plugin= {"html:target/reports/cucumber.html", "json:target/reports/cucumber.json", 
		"pretty:target/reports/cucumber-html-pretty",
		"usage:target/reports/cucumber-usage",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:", 
		"rerun:target/failed_scenarios.txt",
		"pretty"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{
	
	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}

}
