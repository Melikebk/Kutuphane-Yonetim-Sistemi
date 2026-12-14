package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import kontroller.KitapYoneticisi;
import modeller.Kitap;
import uygulama.VeriMerkezi;

public class KitapGuncelleController {

    @FXML private TextField isbnField;
    @FXML private TextField adField;
    @FXML private TextField yazarField;
    @FXML private TextField yilField;
    @FXML private TextField yayinEviField;
    @FXML private TextField turField;
    @FXML private TextField stokField;

    private final KitapYoneticisi kitapYonetici = VeriMerkezi.getKitapYoneticisi();
    private Kitap bulunanKitap;

    @FXML
    private void kitapAra() {

        String isbn = isbnField.getText().trim();

        if (isbn.isEmpty()) {
            uyari("ISBN alanı boş olamaz!");
            return;
        }

        bulunanKitap = kitapYonetici.isbnIleAraHizli(isbn);

        if (bulunanKitap == null) {
            uyari("Bu ISBN ile kitap bulunamadı!");
            return;
        }

        adField.setText(bulunanKitap.getKitapAdi());
        yazarField.setText(bulunanKitap.getYazar());
        yilField.setText(String.valueOf(bulunanKitap.getYayinYili()));
        yayinEviField.setText(bulunanKitap.getYayinEvi());
        turField.setText(bulunanKitap.getTur());
        stokField.setText(String.valueOf(bulunanKitap.getStok()));
    }

    @FXML
    private void kitapGuncelle() {

        if (bulunanKitap == null) {
            uyari("Önce ISBN ile kitap arayın!");
            return;
        }

        try {
            if (!adField.getText().matches("[a-zA-ZğüşöçıİĞÜŞÖÇ0-9 ,.]{1,50}")) {
                uyari("Kitap adı geçersiz!");
                return;
            }

            if (!yazarField.getText().matches("[a-zA-ZğüşöçıİĞÜŞÖÇ ,.]{1,50}")) {
                uyari("Yazar adı yalnızca harf içermelidir!");
                return;
            }

            if (!yayinEviField.getText().matches("[a-zA-ZğüşöçıİĞÜŞÖÇ0-9 ,.]{1,50}")) {
                uyari("Yayınevi bilgisi harf/rakam içerebilir fakat boş olamaz.");
                return;
            }
            
            int yil = Integer.parseInt(yilField.getText().trim());
            if (yil < 1700 || yil > 2025) {
                uyari("Basım yılı 1700 - 2025 arasında olmalıdır!");
                return;
            }

           
            int stok = Integer.parseInt(stokField.getText().trim());
            if (stok < 0) {
                uyari("Stok negatif olamaz!");
                return;
            }
            
            bulunanKitap.setKitapAdi(adField.getText().trim());
            bulunanKitap.setYazar(yazarField.getText().trim());
            bulunanKitap.setYayinYili(yil);
            bulunanKitap.setYayinEvi(yayinEviField.getText().trim());
            bulunanKitap.setTur(turField.getText().trim());
            bulunanKitap.setStok(stok);

            kitapYonetici.dosyayaKaydet();

            uyari("Kitap başarıyla güncellendi!");

        } catch (NumberFormatException e) {
            uyari("Yıl ve stok yalnızca sayı olabilir!");
        }
    }
    
    private void uyari(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
