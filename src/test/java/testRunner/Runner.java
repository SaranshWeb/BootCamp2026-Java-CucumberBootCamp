package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.*;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="C:\\Coforge Java Programs\\CucumberBootCamp\\Features\\EndToEndTesting.feature",
		glue= {"StepDefinition"},
		plugin= {"pretty","html:test-output",
		"json:json_output/cucumber.json",
		"junit:junit_xml/cucumber.xml"},
		monochrome = true
)

public class Runner {

}
