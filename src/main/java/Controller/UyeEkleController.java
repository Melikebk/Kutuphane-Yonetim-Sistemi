package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import kontroller.UyeYoneticisi;
import modeller.Uye;
import uygulama.VeriMerkezi;

public class UyeEkleController {

    @FXML private TextField uyeNoField;
    @FXML private TextField adField;
    @FXML private TextField soyadField;
    @FXML private TextField telefonField;
    @FXML private TextField emailField;
    @FXML private TextArea adresField;

    private final UyeYoneticisi uyeYoneticisi = VeriMerkezi.getUyeYoneticisi();

    @FXML
    public void initialize() {

       
        uyeNoField.setText(uyeYoneticisi.yeniUyeNoUret());
        uyeNoField.setEditable(false);

        
        adField.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ\\s]{0,20}")) {
                adField.setText(oldV);
            }
            updateEmailSuggestion();
        });

        adField.focusedProperty().addListener((obs, oldF, newF) -> {
            if (!newF) adField.setText(capitalize(adField.getText()));
        });

      
        soyadField.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ\\s]{0,20}")) {
                soyadField.setText(oldV);
            }
            updateEmailSuggestion();
        });

        soyadField.focusedProperty().addListener((obs, oldF, newF) -> {
            if (!newF) soyadField.setText(capitalize(soyadField.getText()));
        });

        
        telefonField.textProperty().addListener((obs, oldV, newV) -> {

            String digits = newV.replaceAll("\\D", "");

            if (digits.isEmpty()) {
                telefonField.clear();
                return;
            }

            if (!digits.startsWith("5"))
                digits = "5";

            if (digits.length() > 10)
                digits = digits.substring(0, 10);

            String formatted = formatPhone(digits);

            if (!formatted.equals(newV)) {
                telefonField.setText(formatted);
                telefonField.positionCaret(formatted.length());
            }
        });

        telefonField.setPromptText("5xx xxx xx xx");

        
        emailField.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-Z0-9._@-]{0,40}")) {
                emailField.setText(oldV);
            }
        });

        
        adresField.textProperty().addListener((obs, oldV, newV) -> {
            if (newV.length() > 200) adresField.setText(oldV);
        });
    }


    private String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;

        String[] parts = text.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (String p : parts) {
            if (p.length() > 0) {
                sb.append(p.substring(0, 1).toUpperCase())
                  .append(p.substring(1).toLowerCase())
                  .append(" ");
            }
        }

        return sb.toString().trim();
    }

    private String formatPhone(String d) {

        if (d.length() <= 3)
            return d;

        if (d.length() <= 6)
            return d.substring(0,3) + " " + d.substring(3);

        if (d.length() <= 8)
            return d.substring(0,3) + " " + d.substring(3,6) + " " + d.substring(6);

        return d.substring(0,3) + " " + d.substring(3,6) + " " +
               d.substring(6,8) + " " + d.substring(8);
    }


  
    private void updateEmailSuggestion() {
        String ad = adField.getText().trim().toLowerCase();
        String soyad = soyadField.getText().trim().toLowerCase();

        if (ad.isEmpty() || soyad.isEmpty()) {
            emailField.setPromptText("örn: ad.soyad@gmail.com");
            return;
        }

        emailField.setPromptText(ad + "." + soyad + "@gmail.com");
    }


    @FXML
    private void uyeKaydet() {

        String uyeNo = uyeNoField.getText().trim();
        String ad = adField.getText().trim();
        String soyad = soyadField.getText().trim();
        String telefon = telefonField.getText().replaceAll(" ", "").trim();
        String email = emailField.getText().trim();
        String adres = adresField.getText().trim();

        if (ad.isEmpty() || soyad.isEmpty() || telefon.isEmpty() || email.isEmpty()) {
            mesaj("Hata", "Lütfen tüm zorunlu alanları doldurun!");
            return;
        }

        if (telefon.length() != 10) {
            mesaj("Hata", "Telefon numarası 10 haneli olmalıdır!");
            return;
        }

     
        if (!email.matches("^[a-zA-Z0-9._-]{1,30}@gmail\\.com$")) {
            mesaj(        "Hata",
                    "E-posta yalnızca '@gmail.com' uzantılı olmalıdır.\n" +
                            "Türkçe karakterler (ç, ğ, ı, ö, ş, ü) kullanılamaz.");
            return;
        }

        Uye uye = new Uye(uyeNo, ad, soyad, telefon, email, adres, true);
        uyeYoneticisi.uyeEkle(uye);

        mesaj("Başarılı", "Üye başarıyla kaydedildi!");

        adField.clear();
        soyadField.clear();
        telefonField.clear();
        emailField.clear();
        adresField.clear();
        uyeNoField.setText(uyeYoneticisi.yeniUyeNoUret());
    }

    @FXML
    private void geriDon() {
        try {
            AnchorPane content = (AnchorPane) adField.getScene().lookup("#contentArea");
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/UyeIslemleri.fxml"));
            content.getChildren().setAll(root);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mesaj(String baslik, String icerik) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(baslik);
        a.setContentText(icerik);
        a.show();
    }
}
