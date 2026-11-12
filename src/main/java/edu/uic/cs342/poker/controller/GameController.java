package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import edu.uic.cs342.poker.service.GameService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GameController {

    private final GameService service = new GameService();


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
    @FXML private Label EarningsPlayer1;
    public void handleDeal1Button(ActionEvent event) throws Exception {
        int ante1 = service.parseString(anteField1.getText());
        int pairPlus1 = service.parseString(pairField1.getText());
        if (!service.isValidAnte(ante1)) {
            anteField1.getStyleClass().add("textFieldError");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        anteField1.getStyleClass().remove("textFieldError");
        anteField1.getStyleClass().add("textField");
        if (!service.isValidPairPlus(pairPlus1)) {
            pairField1.getStyleClass().add("textFieldError");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        pairField1.getStyleClass().remove("textFieldError");
        pairField1.getStyleClass().add("textField");

        service.placeDeals(1, ante1, pairPlus1);
        EarningsPlayer1.setText(Integer.toString(service.player1Money));
        if (service.bothPLayersBet()) {
            decisionPhase();
            //Reveal the cards and start a new phase
        }
    }

    @FXML private TextField anteField2;
    @FXML private TextField pairField2;
    @FXML private Label EarningsPlayer2;
    public void handleDeal2Button(ActionEvent event) throws Exception {
        int ante2 = service.parseString(anteField2.getText());
        int pairPlus2 = service.parseString(pairField2.getText());
        if (!service.isValidAnte(ante2)) {
            anteField2.getStyleClass().add("textFieldError");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        anteField2.getStyleClass().remove("textFieldError");
        anteField2.getStyleClass().add("textField");
        if (!service.isValidPairPlus(pairPlus2)) {
            pairField2.getStyleClass().add("textFieldError");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        pairField2.getStyleClass().remove("textFieldError");
        pairField2.getStyleClass().add("textField");

        service.placeDeals(2, ante2, pairPlus2);
        EarningsPlayer2.setText(Integer.toString(service.player2Money));

        if (service.bothPLayersBet()) {
            decisionPhase();
            //Reveal the cards and start a new phase
        }
    }

    private void decisionPhase() {
        changePhaseToDecision();
        revealPlayerCards();
    }

    private void revealPlayerCards() {}

    public void handleBet1Button(ActionEvent event) throws Exception {
        BetButton1.setVisible(false);
        FoldButton1.setVisible(false);
        service.player1Decision = 2;
        service.player1Money -= service.ante1;
        EarningsPlayer1.setText(Integer.toString(service.player1Money));
        changePhaseToResult();
    }
    public void handleBet2Button(ActionEvent event) throws Exception {
        BetButton2.setVisible(false);
        FoldButton2.setVisible(false);
        service.player2Decision = 2;
        service.player2Money -= service.ante2;
        EarningsPlayer2.setText(Integer.toString(service.player2Money));
        changePhaseToResult();
    }
    @FXML Label Fold1;
    public void handleFold1Button(ActionEvent event) throws Exception {
        Fold1.setVisible(true);
        BetButton1.setVisible(false);
        FoldButton1.setVisible(false);
        service.player1Decision = 1;
        changePhaseToResult();
    }
    @FXML Label Fold2;
    public void handleFold2Button(ActionEvent event) throws Exception {
        Fold2.setVisible(true);
        BetButton2.setVisible(false);
        FoldButton2.setVisible(false);
        service.player2Decision = 1;
        changePhaseToResult();
    }

    @FXML private StackPane FirstPhaseBox;
    @FXML private StackPane SecondPhaseBox;
    @FXML private Label GamePhaseInfo;
    @FXML private StackPane ThirdPhaseBox;
    @FXML private Button DealButton1;
    @FXML private Button BetButton1;
    @FXML private Button FoldButton1;
    @FXML private Button DealButton2;
    @FXML private Button BetButton2;
    @FXML private Button FoldButton2;
    private void changePhaseToDecision() {
        FirstPhaseBox.getStyleClass().remove("CurrentStage");
        FirstPhaseBox.getStyleClass().add("PastStage");
        SecondPhaseBox.getStyleClass().remove("FutureStage");
        SecondPhaseBox.getStyleClass().add("CurrentStage");
        GamePhaseInfo.setText("Review your cards, then choose Bet to match your ante, or Fold to give up your ante.");

        DealButton1.setVisible(false);
        DealButton1.setManaged(false);
        DealButton2.setVisible(false);
        DealButton2.setManaged(false);
        BetButton1.setVisible(true);
        BetButton1.setManaged(true);
        FoldButton1.setVisible(true);
        FoldButton1.setManaged(true);
        BetButton2.setVisible(true);
        BetButton2.setManaged(true);
        FoldButton2.setVisible(true);
        FoldButton2.setManaged(true);

        anteField1.setEditable(false);
        pairField1.setEditable(false);
        anteField2.setEditable(false);
        pairField2.setEditable(false);
    }
    private void changePhaseToResult () {
        if (service.player1Decision == 0 || service.player2Decision == 0) {
            return;
        }
        SecondPhaseBox.getStyleClass().remove("CurrentStage");
        SecondPhaseBox.getStyleClass().add("PastStage");
        ThirdPhaseBox.getStyleClass().remove("FutureStage");
        ThirdPhaseBox.getStyleClass().add("CurrentStage");
        GamePhaseInfo.setText("See who won against the dealer and how much each player won or lost.");
    }
}
