package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/click_button.feature",
        glue = "stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
        monochrome = true
)
public class ClickMeRunner extends AbstractTestNGCucumberTests {
}
