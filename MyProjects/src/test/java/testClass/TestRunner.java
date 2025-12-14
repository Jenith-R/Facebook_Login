package testClass;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(features= {"C:\\Users\\Win11\\eclipse-workspace\\MyProjects\\src\\test\\resources\\Login.feature"},
glue= {"stepDefClass",
		"hookClass"},
monochrome=true
)
public class TestRunner {


}
