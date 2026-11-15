package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class InstructionController {
    public void handleBackButton(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/welcome.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 480, 280);
        scene.getStylesheets().add(
                Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());
        ThemeChange.apply(scene);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();;
        stage.setTitle("CS 342 - Three Card Poker");
        ScreenFit.fit(scene);
        stage.setScene(scene);
    }
}
