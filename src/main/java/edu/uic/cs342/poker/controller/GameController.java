package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class GameController {
    @FXML
    public Label CurrentEarnings;
    @FXML
    public Label EarningsPlayer1;
    @FXML
    public Label EarningsPlayer2;

    public void handleBackButton(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/welcome.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 480, 280);
        scene.getStylesheets().add(
                Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();;
        stage.setTitle("CS 342 - Three Card Poker Starter");
        stage.setScene(scene);
    }
    //Place an Ante wager between $5 and $25.
    //Optionally place a Pair Plus wager between $5 and $25.
    //Place a Play wager equal to the Ante to continue after seeing their cards.
     //Fold instead of placing the Play wager.
}
