package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import kontroller.OduncIslemleri;
import kontroller.KitapYoneticisi;
import modeller.Odunc;
import uygulama.VeriMerkezi;

public class IadeController {

    @FXML private TextField txtIsbn;

    private final OduncIslemleri oduncYonetici = VeriMerkezi.getOduncIslemleri();
    private final KitapYoneticisi kitapYonetici = VeriMerkezi.getKitapYoneticisi();

    @FXML
    private void iadeEt() {

        String isbn = txtIsbn.getText().trim();

        if (isbn.isEmpty()) {
            uyari("Lütfen ISBN girin!");
            return;
        }

       
        var kitap = kitapYonetici.isbnIleAraHizli(isbn);
        if (kitap == null) {
            uyari("Bu ISBN'e ait kitap bulunamadı!");
            return;
        }

      
        Odunc od = oduncYonetici.oduncBulAktif(isbn);
        if (od == null) {
            uyari("Bu kitap şu anda ödünç görünmüyor!");
            return;
        }

    
        boolean sonuc = oduncYonetici.iadeEt(isbn, kitap);

        if (sonuc) {
            uyari("Kitap başarıyla iade edildi!");
            temizle();
        } else {
            uyari("İade işlemi sırasında bir hata oluştu!");
        }
    }

    @FXML
    private void temizle() {
        txtIsbn.clear();
    }

    private void uyari(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
