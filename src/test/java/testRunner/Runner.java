package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\PropaDatta\\IdeaProjects\\cucumber-project\\src\\test\\java\\features\\login.feature",
        glue= "stepDefinition",
        //plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
tags ="@Smoke"
        )





public class Runner extends AbstractTestNGCucumberTests {
}
