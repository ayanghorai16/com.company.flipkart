package com.company.flipkartDemo.testRunner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/FeatureFile"
        ,glue = {"com/company/flipkartDemo/stepDefination"}
        ,tags = "@apiTest"
        ,monochrome = true
        ,stepNotifications = true
        ,plugin = {"pretty","html:target/cucumber-reports/reports.html"
        ,"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}


)
public class Runner {


}
