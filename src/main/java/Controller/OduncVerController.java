package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import kontroller.OduncIslemleri;
import kontroller.KitapYoneticisi;
import kontroller.UyeYoneticisi;
import uygulama.VeriMerkezi;

public class OduncVerController {

    @FXML private TextField txtUyeNo;
    @FXML private TextField txtIsbn;

    private final UyeYoneticisi uyeYonetici = VeriMerkezi.getUyeYoneticisi();
    private final KitapYoneticisi kitapYonetici = VeriMerkezi.getKitapYoneticisi();
    private final OduncIslemleri oduncYonetici = VeriMerkezi.getOduncIslemleri();

    @FXML
    private void oduncVer() {

        String uyeNo = txtUyeNo.getText().trim();
        String isbn = txtIsbn.getText().trim();

        if (uyeNo.isEmpty() || isbn.isEmpty()) {
            uyari("Lütfen tüm alanları doldurun!");
            return;
        }

 
        if (uyeYonetici.uyeAraHizli(uyeNo) == null) {
            uyari("Bu üye bulunamadı!");
            return;
        }

      
        var kitap = kitapYonetici.isbnIleAraHizli(isbn);
        if (kitap == null) {
            uyari("Bu ISBN numarasına sahip kitap bulunamadı!");
            return;
        }

       
        if (!kitap.getDurum().equals("Müsait")) {
            uyari("Bu kitap ödünç verilemez! (Durum: Ödünçte)");
            return;
        }


        boolean sonuc = oduncYonetici.oduncVer(uyeNo, kitap);
        kitapYonetici.dosyayaKaydet();

        if (!sonuc) {
            uyari("Kitap ödünç verilirken bir hata oluştu!");
            return;
        }

        uyari("Kitap başarıyla ödünç verildi!\n" +
              "İade süresi: 1 hafta (otomatik hesaplandı)");
       
        temizle();
    }

    @FXML
    private void temizle() {
        txtUyeNo.clear();
        txtIsbn.clear();
    }

    private void uyari(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
