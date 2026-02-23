package com.cristian.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/ui_smoke_bancolombia.feature",
        glue = "com.cristian.automation.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class UISmokeRunnerTest {
}