package org.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features",

        glue = {
                "org.example.stepdefinitions",
                "org.example.stepdefinitions.api"
        },

        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json",
                "junit:target/cucumber.xml"
        },

        monochrome = true,

        tags = "not @ignore"
)

public class TestRunner
        extends AbstractTestNGCucumberTests {

}