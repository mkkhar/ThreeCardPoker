package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import edu.uic.cs342.poker.service.GameSession;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;


public class WelcomeController {
    @FXML
    private Label welcomeLabel;

    @FXML
    private void handleStartButton(ActionEvent event) throws Exception {
        GameSession.newGame();
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/game.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 480, 280);
        scene.getStylesheets().add(
                Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());
        ThemeChange.apply(scene);
        ScreenFit.fit(scene);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();;
        stage.setTitle("CS 342 - Three Card Poker");
        stage.setScene(scene);
    }

    @FXML
    private void handleInstructionButton(ActionEvent event) throws Exception{
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/instruction.fxml"));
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

    @FXML
    private void handleExitButton() {
        Platform.exit();
    }

    @FXML
    private void handleThemeButton(ActionEvent event) {
        ThemeChange.toggle(((Node) event.getSource()).getScene());
    }

}
