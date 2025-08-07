package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/java/cucumber",
		glue="academy.SeleniumGluecode",
		tags="@SubmitOrder",
		monochrome=true,
		plugin={"json:target/cucumber.json", "pretty", "html:target/cucumber-html-reports"}
//		plugin= {"html:target/cucumber.html"}
		)

public class TestRunner extends AbstractTestNGCucumberTests {

}
