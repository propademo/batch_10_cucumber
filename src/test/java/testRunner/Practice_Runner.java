package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\PropaDatta\\IdeaProjects\\cucumber-project\\src\\test\\java\\features\\Practice.feature",
        glue= "stepDefinition",
        tags ="@Smoke"
        )





public class Practice_Runner extends AbstractTestNGCucumberTests {
}
