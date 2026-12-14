package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class UyeIslemleriController {

    @FXML
    private AnchorPane contentArea;

    public static UyeIslemleriController instance;

    @FXML
    public void initialize() {
        instance = this;
    }

    private void loadIntoContent(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(root);

            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);

        } catch (Exception e) {
            System.out.println("FXML yükleme hatası: " + fxmlPath);
            e.printStackTrace();
        }
    }

    public static void loadStatic(String fxmlPath) {
        if (instance != null) {
            instance.loadIntoContent(fxmlPath);
        }
    }

    @FXML
    private void uyeEkleGit() {
        loadIntoContent("/fxml/uyeEkle.fxml");
    }

    @FXML
    private void uyeListeleGit() {
        loadIntoContent("/fxml/uyeListeleme.fxml");
    }

    @FXML
    private void uyeGuncelleGit() {
        loadIntoContent("/fxml/uyeGuncelleme.fxml");
    }

    @FXML
    private void uyeSilGit() {
        loadIntoContent("/fxml/uyeSil.fxml");
    }
}
