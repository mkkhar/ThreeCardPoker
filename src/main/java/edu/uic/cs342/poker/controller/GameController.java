package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import edu.uic.cs342.poker.service.GameService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GameController {

    private final GameService service = new GameService();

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
    @FXML
    private TextField anteField1;
    @FXML
    private TextField pairField1;

    public void handleDeal1Button(ActionEvent event) throws Exception {
        acceptingDeal(1);
    }

    @FXML private TextField anteField2;
    @FXML private TextField pairField2;
    public void handleDeal2Button(ActionEvent event) throws Exception {
        acceptingDeal(2);
    }



    private void acceptingDeal(int player) {
        int ante2 = service.parseString(anteField2.getText());
        int pairPlus2 = service.parseString(pairField2.getText());
        if (!service.isValidAnte(ante2)) {
            anteField2.getStyleClass().add("textFieldError");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        if (!service.isValidPairPlus(pairPlus2)) {
            pairField2.getStyleClass().add("textFieldError");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        anteField2.getStyleClass().remove("textFieldError");
        anteField2.getStyleClass().add("textField");
        pairField2.getStyleClass().remove("textFieldError");
        pairField2.getStyleClass().add("textField");
        if (service.placeBets(player, ante2, pairPlus2) == 1) {
            changePhaseToDecision();
            //Reveal the cards and start a new phase
        }
    }

    @FXML private StackPane FirstPhaseBox;
    @FXML private StackPane SecondPhaseBox;
    @FXML private Label GamePhaseInfo;
    @FXML private StackPane ThirdPhaseBox;
    private void changePhaseToDecision() {
        FirstPhaseBox.getStyleClass().remove("CurrentStage");
        FirstPhaseBox.getStyleClass().add("PastStage");
        SecondPhaseBox.getStyleClass().remove("FutureStage");
        SecondPhaseBox.getStyleClass().add("CurrentStage");
        GamePhaseInfo.setText("Review your cards, then choose Bet to match your ante, or Fold to give up your ante.");
    }
    private void changePhaseToReveal () {
        SecondPhaseBox.getStyleClass().remove("CurrentStage");
        SecondPhaseBox.getStyleClass().add("PastStage");
        ThirdPhaseBox.getStyleClass().remove("FutureStage");
        ThirdPhaseBox.getStyleClass().add("CurrentStage");
        GamePhaseInfo.setText("See who won against the dealer and how much each player won or lost.");
    }
}
