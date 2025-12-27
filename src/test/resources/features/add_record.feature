Feature: Web Tables Add Record Testi

  Scenario: Yeni kayıt eklenmesi, güncellenmesi ve doğrulanması
    Given kullanıcı Web Tables sayfasındadır
    When kullanıcı ADD butonuna tıklar
    And kullanıcı yeni bir kayıt ekler
    And kullanıcı eklenen kaydı düzenler
    Then kaydın güncellendiğini doğrular
