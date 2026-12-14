package Controller;

import java.util.Map;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.chart.PieChart;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import uygulama.VeriMerkezi;

public class KitapIslemleriControlleri {

    @FXML
    private StackPane contentArea;

    private void loadPage(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private AnchorPane grafikPaneli;

    public void initialize() {

        Map<String, Integer> turSayilari = VeriMerkezi.getKitapYoneticisi().kitapTurSayisiGetir();

        ObservableList<PieChart.Data> veriListesi = FXCollections.observableArrayList();

        for (String tur : turSayilari.keySet()) {
            veriListesi.add(new PieChart.Data(tur, turSayilari.get(tur)));
        }

        PieChart chart = new PieChart(veriListesi);
        chart.setTitle("Kitap Türleri Dağılımı");
        chart.setLabelsVisible(true);

    
        grafikPaneli.getChildren().add(chart);

        AnchorPane.setTopAnchor(chart, 0.0);
        AnchorPane.setBottomAnchor(chart, 0.0);
        AnchorPane.setLeftAnchor(chart, 0.0);
        AnchorPane.setRightAnchor(chart, 0.0);
    }

    @FXML
    private void kitapEkle() {
        loadPage("/fxml/kitapEkle.fxml");
    }

    @FXML
    private void kitapListele() {
        loadPage("/fxml/KitapListele.fxml");
    }

    @FXML
    private void kitapGuncelle() {
        loadPage("/fxml/kitapGuncelle.fxml");
    }

    @FXML
    private void kitapSil() {
        loadPage("/fxml/kitapSil.fxml");
    }
}
