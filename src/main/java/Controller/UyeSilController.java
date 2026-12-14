package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import kontroller.UyeYoneticisi;
import uygulama.VeriMerkezi;

public class UyeSilController {

    @FXML private TextField txtUyeNo;

    private final UyeYoneticisi uyeYonetici = VeriMerkezi.getUyeYoneticisi();

    @FXML
    private void uyeSil() {

        String no = txtUyeNo.getText().trim();

        if (no.isEmpty()) {
            uyari("Lütfen üye numarasını giriniz!");
            return;
        }

        boolean silindi = uyeYonetici.uyeSil(no);

        if (silindi) {
            bilgi("Üye başarıyla silindi.");
        } else {
            uyari("Bu numaraya ait üye bulunamadı.");
        }
    }

    @FXML
    private void iptal() {
        txtUyeNo.clear();
    }

    private void uyari(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }

    private void bilgi(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
