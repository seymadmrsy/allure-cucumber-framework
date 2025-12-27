package stepdefinitions;

import io.cucumber.java.en.*;
import pages.WebTablesPage;

import static com.codeborne.selenide.Selenide.open;

public class AddRecordSteps {

    WebTablesPage webTablesPage = new WebTablesPage();

    // Testte kullandığın email ile birebir
    String email = "seymadmrsy@gmail.com";

    @Given("kullanıcı Web Tables sayfasındadır")
    public void kullanici_web_tables_sayfasindadir() {
        open("https://demoqa.com/webtables");
    }

    @When("kullanıcı ADD butonuna tıklar")
    public void kullanici_add_butonuna_tiklar() {
        webTablesPage.clickAdd();
    }

    @When("kullanıcı yeni bir kayıt ekler")
    public void kullanici_yeni_bir_kayit_ekler() {
        webTablesPage.formDoldur(
                "Şeyma",
                "DEMİRSOY",
                email,
                "29",
                "35000",
                "Test Uzmanı"
        );
    }

    @When("kullanıcı eklenen kaydı düzenler")
    public void kullanici_eklenen_kaydi_duzenler() {
        webTablesPage.clickEditByEmail(email);
        webTablesPage.updateSalaryAndDepartment(
                "50000",
                "QA Tester"
        );
    }

    @Then("kaydın güncellendiğini doğrular")
    public void kaydin_guncellendigini_dogrular() {
        webTablesPage.verifyUpdatedValues(
                email,
                "50000",
                "QA Tester"
        );
    }
}
