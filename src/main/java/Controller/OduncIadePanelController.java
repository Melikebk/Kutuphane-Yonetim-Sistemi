package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class OduncIadePanelController {

    @FXML
    private AnchorPane icerikAlan;

    private void loadPage(String path) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(path));
            icerikAlan.getChildren().setAll(root);

            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);

        } catch (Exception e) {
            System.out.println("FXML yükleme hatası: " + path);
            e.printStackTrace();
        }
    }

    @FXML
    private void acOduncVer() {
        loadPage("/fxml/odunc.fxml");
    }

    @FXML
    private void acIadeEt() {
        loadPage("/fxml/iade.fxml");
    }
}
