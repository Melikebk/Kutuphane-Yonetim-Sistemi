package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import uygulama.VeriMerkezi;
import kontroller.KitapYoneticisi;
import modeller.Kitap;

public class KitapEkleController {

    @FXML private TextField adField;
    @FXML private TextField yazarField;
    @FXML private TextField yayinEviField;
    @FXML private TextField yilField;
    @FXML private TextField turField;
    @FXML private TextField stokField;

    private final KitapYoneticisi kitapYoneticisi = VeriMerkezi.getKitapYoneticisi();

    
    @FXML
    public void initialize() {

       
        yayinEviField.textProperty().addListener((obs, oldV, newV) -> {
            if (newV.length() > 20) {
                yayinEviField.setText(oldV); 
            }
        });
    }

    @FXML
    private void kitapKaydet() {

        try {
            String ad = adField.getText().trim();
            String yazar = yazarField.getText().trim();
            String yayinEvi = yayinEviField.getText().trim();
            String tur = turField.getText().trim();

           
            if (ad.isEmpty() || yazar.isEmpty() || yayinEvi.isEmpty() || tur.isEmpty() ||
                yilField.getText().isEmpty() || stokField.getText().isEmpty()) {

                uyari("Lütfen tüm alanları doldurun!");
                return;
            }

           
            int yil = Integer.parseInt(yilField.getText().trim());
            if (yil < 1700 || yil > 2025) {
                uyari("Basım yılı 1700 - 2025 arasında olmalıdır!");
                return;
            }

           
            if (!ad.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ0-9 ]{1,50}")) {
                uyari("Kitap adı sadece harf/rakam içerebilir!");
                return;
            }
            if (!yazar.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ ]+")) {
                uyari("Yazar adı sadece harf içerebilir!");
                return;
            }
            if (!yayinEvi.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ ]+")) {
                uyari("Yayın evi sadece harf içerebilir!");
                return;
            }
            if (!tur.matches("[a-zA-ZğüşöçıİĞÜŞÖÇ ]+")) {
                uyari("Tür sadece harf içerebilir!");
                return;
            }


           
            int stok = Integer.parseInt(stokField.getText().trim());
            if (stok < 0) {
                uyari("Stok sayısı negatif olamaz!");
                return;
            }

           
            String isbn = kitapYoneticisi.yeniIsbnUret();

            Kitap k = new Kitap(
                    isbn,
                    ad,
                    yazar,
                    yil,
                    yayinEvi,
                    tur,
                    stok     
            );

            kitapYoneticisi.kitapEkle(k);
            uyari("Kitap başarıyla kaydedildi!");

       
            adField.clear();
            yazarField.clear();
            yayinEviField.clear();
            yilField.clear();
            turField.clear();
            stokField.clear();

        } catch (NumberFormatException e) {
            uyari("Basım yılı ve stok sayısal olmalıdır!");
        }
        
        
    }

    private void uyari(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
