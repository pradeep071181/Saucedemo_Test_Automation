package com.sr2.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(plugin = { "pretty", "html:target/cucumber-reports/cucumber.html","json:target/cucumber-reports/cucumber.json","junit:target/cucumber-reports/cucumber.xml" },
		glue = { "com.sr2.steps" },
		features = "classpath:featureFiles/"
		,tags = "@regression"
		,monochrome=true
)

public class TestRunner {
	
}
