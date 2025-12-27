package stepdefinitions;

import io.cucumber.java.en.*;
import pages.ButtonsPage;

import static com.codeborne.selenide.Selenide.open;

public class ClickButtonSteps {

    ButtonsPage buttonsPage = new ButtonsPage();

    @Given("kullanıcı Elements sayfasındadır")
    public void user_is_on_elements_page() {
        open("https://demoqa.com/elements");
    }

    @When("kullanıcı Buttons bölümüne gider")
    public void user_navigates_to_buttons() {
        buttonsPage.goToButtons();
    }

    @When("kullanıcı Click Me butonuna tıklar")
    public void user_clicks_click_me() {
        buttonsPage.clickMe();
    }

    @Then("ekranda mesajin dogru sekilde goruntulendigini kontrol eder")
    public void success_message_should_appear() {
        buttonsPage.dogruMu();
    }
}
