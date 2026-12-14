package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import kontroller.UyeYoneticisi;
import modeller.Uye;
import uygulama.VeriMerkezi;

public class UyeGuncelleController {

    @FXML private TextField uyeNoField;
    @FXML private TextField adField;
    @FXML private TextField soyadField;
    @FXML private TextField telefonField;
    @FXML private TextField epostaField;
    @FXML private TextArea adresField;

    private final UyeYoneticisi uyeYonetici = VeriMerkezi.getUyeYoneticisi();
    private Uye bulunanUye;

    @FXML
    private void uyeGetir() {
        String no = uyeNoField.getText().trim();
        bulunanUye = uyeYonetici.uyeAraHizli(no);

        if (bulunanUye == null) {
            uyari("Bu üye numarası bulunamadı!");
            return;
        }

        adField.setText(bulunanUye.getAd());
        soyadField.setText(bulunanUye.getSoyad());
        telefonField.setText(formatTelefon(bulunanUye.getTelefon()));
        epostaField.setText(bulunanUye.getEmail());
        adresField.setText(bulunanUye.getAdres());
    }

    @FXML
    private void uyeGuncelle() {

        if (bulunanUye == null) {
            uyari("Önce üyeyi getiriniz!");
            return;
        }
        
        String ad = adField.getText().trim();
        if (!ad.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ\\s]{1,20}")) {
            uyari("Ad sadece harf içerebilir ve en fazla 20 karakter olabilir!");
            return;
        }

        String soyad = soyadField.getText().trim();
        if (!soyad.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ\\s]{1,20}")) {
            uyari("Soyad sadece harf içerebilir ve en fazla 20 karakter olabilir!");
            return;
        }
        
        String tel = telefonField.getText().replaceAll("[^0-9]", "");

        if (!tel.startsWith("5")) {
            uyari("Telefon numarası 5 ile başlamalıdır!");
            return;
        }
        if (tel.length() != 10) {
            uyari("Telefon numarası 10 haneli olmalıdır!");
            return;
        }

        String email = epostaField.getText().trim().toLowerCase();
        if (!email.endsWith("@gmail.com")) {
            uyari("E-posta yalnızca @gmail.com ile bitmelidir!");
            return;
        }
        if (!email.matches("^[a-z0-9._%+-]+@gmail\\.com$")) {
            uyari("Geçerli bir Gmail adresi giriniz!");
            return;
        }

        boolean basarili = uyeYonetici.uyeGuncelle(
                uyeNoField.getText().trim(),
                ad,
                soyad,
                tel,
                email,
                adresField.getText().trim()
        );

        if (basarili)
            uyari("Üye başarıyla güncellendi!");
        else
            uyari("Güncelleme sırasında hata oluştu!");
    }

    @FXML
    private void geriGit() {
        UyeIslemleriController.loadStatic("/fxml/UyeIslemleri.fxml");
    }

    private String formatTelefon(String tel) {
        tel = tel.replaceAll("[^0-9]", "");
        if (tel.length() != 10) return tel;

        return tel.substring(0, 3) + " " +
               tel.substring(3, 6) + " " +
               tel.substring(6, 8) + " " +
               tel.substring(8);
    }

    private void uyari(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
