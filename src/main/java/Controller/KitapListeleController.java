package Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import kontroller.KitapYoneticisi;
import modeller.Kitap;
import uygulama.VeriMerkezi;

public class KitapListeleController {

    @FXML private TableView<Kitap> kitapTablo;
    @FXML private TableColumn<Kitap, String> colISBN;
    @FXML private TableColumn<Kitap, String> colAd;
    @FXML private TableColumn<Kitap, String> colYazar;
    @FXML private TableColumn<Kitap, String> colYayinEvi;
    @FXML private TableColumn<Kitap, Integer> colYil;
    @FXML private TableColumn<Kitap, String> colTur;
    @FXML private TableColumn<Kitap, Integer> colStok;
    @FXML private TableColumn<Kitap, String> colDurum; 

    private final KitapYoneticisi kitapYonetici =
            VeriMerkezi.getKitapYoneticisi();

    @FXML
    public void initialize() {


        colISBN.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAd.setCellValueFactory(new PropertyValueFactory<>("kitapAdi"));
        colYazar.setCellValueFactory(new PropertyValueFactory<>("yazar"));
        colYayinEvi.setCellValueFactory(new PropertyValueFactory<>("yayinEvi"));
        colYil.setCellValueFactory(new PropertyValueFactory<>("yayinYili"));
        colTur.setCellValueFactory(new PropertyValueFactory<>("tur"));
        colStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

  
        colDurum.setCellValueFactory(new PropertyValueFactory<>("durum"));

        tabloyuDoldur();
    }


    private void tabloyuDoldur() {


        kitapYonetici.dosyadanYukle();

        Kitap[] liste = kitapYonetici.tumKitaplar();

        if (liste == null) return;

        ObservableList<Kitap> data =
                FXCollections.observableArrayList(liste);

        kitapTablo.setItems(data);
        kitapTablo.refresh(); 
    }

    @FXML
    private void yenile() {
        tabloyuDoldur();
    }
}
