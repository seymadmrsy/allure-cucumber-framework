Feature: Click Button Test

  Scenario: Click Me butonuna tıklanması ve mesaj kontrolü
    Given kullanıcı Elements sayfasındadır
    When kullanıcı Buttons bölümüne gider
    And kullanıcı Click Me butonuna tıklar
    Then ekranda mesajin dogru sekilde goruntulendigini kontrol eder
