package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import kontroller.KitapYoneticisi;
import modeller.Kitap;
import uygulama.VeriMerkezi;

public class KitapSilController {

    @FXML private TextField isbnField;
    @FXML private TextArea bilgiArea;

    private final KitapYoneticisi kitapYonetici =
            VeriMerkezi.getKitapYoneticisi();

    private Kitap seciliKitap = null;

    @FXML
    private void kitapAra() {

        String isbn = isbnField.getText().trim();

        if (isbn.isEmpty()) {
            showAlert("Hata", "ISBN alanı boş bırakılamaz!");
            return;
        }

        Kitap k = kitapYonetici.isbnIleAraHizli(isbn);

        if (k == null) {
            showAlert("Bilgi", "Bu ISBN ile kayıtlı kitap bulunamadı.");
            bilgiArea.clear();
            seciliKitap = null;
            return;
        }

        if (k.getDurum().equals("Ödünçte")) {
            bilgiArea.setText(
                    k.toString() +
                    "\n\n⚠ Bu kitap şu anda ödünçte. Silinemez!"
            );
        } else {
            bilgiArea.setText(k.toString());
        }

        seciliKitap = k;
    }

    @FXML
    private void sil() {

        if (seciliKitap == null) {
            showAlert("Hata", "Önce silinecek kitabı arayın.");
            return;
        }
        if (seciliKitap.getDurum().equals("Ödünçte")) {
            showAlert("Hata", "Bu kitap ödünçte olduğu için silinemez!");
            return;
        }

        boolean sonuc = kitapYonetici.kitapSil(seciliKitap.getIsbn());

        if (sonuc) {

            showAlert("Başarılı", "Kitap silindi.");

            bilgiArea.clear();
            isbnField.clear();
            seciliKitap = null;

            kitapYonetici.dosyayaKaydet();

        } else {
            showAlert("Hata", "Silme işlemi başarısız!");
        }
    }

    private void showAlert(String baslik, String mesaj) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(mesaj);
        alert.showAndWait();
    }
}
