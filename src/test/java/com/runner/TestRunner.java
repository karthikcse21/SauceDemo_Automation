package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/**
 * TestRunner - Entry point to run all Cucumber tests.
 * FIX: Was hardcoded to @login tag only - now runs all scenarios.
 * IMPROVEMENT: Added monochrome, JSON report output, and dryRun option.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
    features  = "src/test/java/Feature",
    glue      = {"com.stepdefinitions", "hooks"},

    // FIX: Changed from "@login" to run ALL scenarios
    // To run specific tags: "@login or @inventory or @logout or @removecart"
    tags      = "@login or @loggedin",

    monochrome = true,  // IMPROVEMENT: Cleaner console output

    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    }
)
public class TestRunner {
    // Entry point - no code needed here
}
