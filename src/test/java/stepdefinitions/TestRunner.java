package stepdefinitions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags="",features= {"src/test/resources/features/login.feature"},glue= {"stepdefinitions"},plugin={"pretty"})
public class TestRunner extends AbstractTestNGCucumberTests {


}
