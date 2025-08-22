package org.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

//@RunWith(Cucumber.class)
//@CucumberOptions(
//		features = "./src/test/resources/featureFiles/FBFeature.feature",
//		glue = "org.test",
//		publish = true,
//		plugin = {"pretty", "html:target/output.html",}
//		)

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "./src/test/resources/featureFiles/orangeHRMFeature.feature",
		glue = "org.test",
		publish = true,
		plugin = {"pretty", "html:target/output.html",}
		)
public class TestRunner {

}
