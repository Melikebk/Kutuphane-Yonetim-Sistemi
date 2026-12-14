package Controller;


import javafx.scene.Node;

import javafx.scene.control.Label;  

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class KontrolPaneliController {

    @FXML
    private AnchorPane contentArea;
    private void loadPage(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(root);

            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void anaSayfaGit(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AnaMenü.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Ana menüye dönüş sırasında hata oluştu!");
        }
    }


    @FXML
    private void kitapIslemleriGit() {
        loadPage("/fxml/KitapIslemleri.fxml");
    }

    @FXML
    private void uyeIslemleriGit() {
        loadPage("/fxml/UyeIslemleri.fxml");
    }
    @FXML
    private Label welcomeLabel;
    public void setUsername(String username) {
        welcomeLabel.setText("Hoş geldiniz, " + username);
    }
    @FXML
    private void oduncIadeGit() {
        loadPage("/fxml/oduncIade.fxml");
    }

    @FXML
    private void cikisYap() {
        System.exit(0);
    }
}
