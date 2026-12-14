package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import kontroller.UyeYoneticisi;
import modeller.Uye;
import uygulama.VeriMerkezi;

public class UyeListeleController {

    @FXML private TableView<Uye> uyeTablo;

    @FXML private TableColumn<Uye, String> colUyeNo;
    @FXML private TableColumn<Uye, String> colAd;
    @FXML private TableColumn<Uye, String> colSoyad;
    @FXML private TableColumn<Uye, String> colTelefon;
    @FXML private TableColumn<Uye, String> colEmail;
    @FXML private TableColumn<Uye, String> colAdres;

    private final UyeYoneticisi uyeYonetici = VeriMerkezi.getUyeYoneticisi();

    @FXML
    public void initialize() {

        try {
            colUyeNo.setCellValueFactory(new PropertyValueFactory<>("uyeNo"));
            colAd.setCellValueFactory(new PropertyValueFactory<>("ad"));
            colSoyad.setCellValueFactory(new PropertyValueFactory<>("soyad"));
            colTelefon.setCellValueFactory(new PropertyValueFactory<>("telefon"));
            colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
            colAdres.setCellValueFactory(new PropertyValueFactory<>("adres"));

            tabloYukle();

        } catch (Exception e) {
            hata("Üye listeleme sırasında hata oluştu: " + e.getMessage());
        }
    }

    @FXML
    private void tabloYenile() {
        tabloYukle();
    }

    private void tabloYukle() {
        uyeTablo.getItems().setAll(uyeYonetici.tumUyeler());
    }

    private void hata(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
