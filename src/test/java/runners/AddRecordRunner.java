package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/add_record.feature",
        glue = "stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-reports.html",
                 "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
        monochrome = true
)
public class AddRecordRunner extends AbstractTestNGCucumberTests {
}
