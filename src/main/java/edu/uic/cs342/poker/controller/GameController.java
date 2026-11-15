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
import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.service.GameSession;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Optional;


public class GameController {

    private final GameService service = GameSession.service();

    @FXML private Label TotalWinningsNumber;
    @FXML private Button ResultsButton;
    @FXML private StackPane dillerCard1;
    @FXML private StackPane dillerCard2;
    @FXML private StackPane dillerCard3;
    @FXML private StackPane FirstPlayerCard1;
    @FXML private StackPane SecondPlayerCard1;
    @FXML private StackPane ThirdPlayerCard1;
    @FXML private StackPane FirstPlayerCard2;
    @FXML private StackPane SecondPlayerCard2;
    @FXML private StackPane ThirdPlayerCard3;

    @FXML
    private void initialize() {
        // the game rules call the wager "Play", so the buttons say Play
        BetButton1.setText("Play");
        BetButton2.setText("Play");
        updateMoney();
    }

    public void handleBackButton(ActionEvent event) throws Exception {
        if (service.hasActiveGame()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                    "Going back to the main menu ends the current game and clears the winnings. Leave anyway?",
                    ButtonType.YES, ButtonType.NO);
            alert.setHeaderText("Game in progress");
            Optional<ButtonType> answer = alert.showAndWait();
            if (answer.isEmpty() || answer.get() != ButtonType.YES) {
                return;
            }
        }
        GameSession.newGame();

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
            GamePhaseInfo.setText("Left player: The Ante must be a whole number from $5 to $25.");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        anteField1.getStyleClass().remove("textFieldError");
        anteField1.getStyleClass().add("textField");
        if (!service.isValidPairPlus(pairPlus1)) {
            pairField1.getStyleClass().add("textFieldError");
            GamePhaseInfo.setText("Left player: Pair Plus is optional. Leave it empty or enter a whole number from $5 to $25.");
            //error handling (turn it red or indicate error in other way)
            return;
        }
        pairField1.getStyleClass().remove("textFieldError");
        pairField1.getStyleClass().add("textField");

        service.placeDeals(1, ante1, pairPlus1);
        anteField1.setEditable(false);
        pairField1.setEditable(false);
        DealButton1.setDisable(true);
        updateMoney();
        if (service.bothPLayersBet()) {
            decisionPhase();
        } else {
            GamePhaseInfo.setText("Left player has bet. Waiting for the other player to place their Ante.");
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
        anteField2.setEditable(false);
        pairField2.setEditable(false);
        DealButton2.setDisable(true);
        updateMoney();

        if (service.bothPLayersBet()) {
            decisionPhase();
        } else {
            GamePhaseInfo.setText("Right player has bet. Waiting for the other player to place their Ante.");
        }
    }

    private void decisionPhase() {
        changePhaseToDecision();
        revealPlayerCards();
    }
    //added in the animation here
    private void revealPlayerCards() {
        ArrayList<Card> hand1 = service.getPlayerHand(1);
        ArrayList<Card> hand2 = service.getPlayerHand(2);
        StackPane[] panes1 = {FirstPlayerCard1, SecondPlayerCard1, ThirdPlayerCard1};
        StackPane[] panes2 = {FirstPlayerCard2, SecondPlayerCard2, ThirdPlayerCard3};

        for (int i = 0; i < 3; i++) {
            showFace(panes1[i], hand1.get(i));
            showFace(panes2[i], hand2.get(i));
            fadeIn(panes1[i], i * 150);
            fadeIn(panes2[i], i * 150);
        }
    }

    public void handleBet1Button(ActionEvent event) throws Exception {
        BetButton1.setVisible(false);
        FoldButton1.setVisible(false);
        service.placePlay(1);
        updateMoney();
        changePhaseToResult();
    }
    public void handleBet2Button(ActionEvent event) throws Exception {
        BetButton2.setVisible(false);
        FoldButton2.setVisible(false);
        service.fold(2);
        updateMoney();
        changePhaseToResult();
    }
    @FXML Label Fold1;
    public void handleFold1Button(ActionEvent event) throws Exception {
        Fold1.setVisible(true);
        BetButton1.setVisible(false);
        FoldButton1.setVisible(false);
        service.fold(1);
        updateMoney();
        changePhaseToResult();
    }
    @FXML Label Fold2;
    public void handleFold2Button(ActionEvent event) throws Exception {
        Fold2.setVisible(true);
        BetButton2.setVisible(false);
        FoldButton2.setVisible(false);
        service.fold(2);
        updateMoney();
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
        GamePhaseInfo.setText("Review your cards, then choose Play to match your Ante, or Fold to give up your Ante and Pair Plus.");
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
        if (!service.bothPlayersDecided()) {
            return;
        }
        SecondPhaseBox.getStyleClass().remove("CurrentStage");
        SecondPhaseBox.getStyleClass().add("PastStage");
        ThirdPhaseBox.getStyleClass().remove("FutureStage");
        ThirdPhaseBox.getStyleClass().add("CurrentStage");
        GamePhaseInfo.setText("The dealer's cards are shown. Click View Results to see who won.");

        service.resolveRound();
        updateMoney();
        revealDealerCards();

        ResultsButton.setVisible(true);
        pulse(ResultsButton);    }

    private void revealDealerCards() {
        ArrayList<Card> hand = service.getDealerHand();
        StackPane[] panes = {dillerCard1, dillerCard2, dillerCard3};
        for (int i = 0; i < 3; i++) {
            flip(panes[i], hand.get(i), i * 250);
        }
    }

    private void showFace(StackPane pane, Card card) {
        pane.getStyleClass().remove("dillerCardClosed");
        if (!pane.getStyleClass().contains("cardFace")) {
            pane.getStyleClass().add("cardFace");
        }
        Label text = new Label(CardFormatter.shortText(card));
        if (CardFormatter.isRed(card)) {
            text.getStyleClass().add("cardTextRed");
        } else {
            text.getStyleClass().add("cardText");
        }
        pane.setAccessibleText(CardFormatter.spokenText(card));
        pane.getChildren().clear();
        pane.getChildren().add(text);
    }

    private void fadeIn(StackPane pane, int delayMillis) {
        FadeTransition fade = new FadeTransition(Duration.millis(500), pane);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.setDelay(Duration.millis(delayMillis));
        fade.play();
    }

    private void flip(StackPane pane, Card card, int delayMillis) {
        ScaleTransition close = new ScaleTransition(Duration.millis(200), pane);
        close.setFromX(1);
        close.setToX(0);
        close.setDelay(Duration.millis(delayMillis));
        // at the middle of the flip, swap the back of the card for its face
        close.setOnFinished(e -> showFace(pane, card));

        ScaleTransition open = new ScaleTransition(Duration.millis(200), pane);
        open.setFromX(0);
        open.setToX(1);

        new SequentialTransition(close, open).play();
    }

    private void pulse(Node node) {
        ScaleTransition grow = new ScaleTransition(Duration.millis(350), node);
        grow.setFromX(1);
        grow.setFromY(1);
        grow.setToX(1.2);
        grow.setToY(1.2);
        grow.setCycleCount(4);
        grow.setAutoReverse(true);
        grow.play();
    }

    private void updateMoney() {
        EarningsPlayer1.setText(Integer.toString(service.getMoney(1)));
        EarningsPlayer2.setText(Integer.toString(service.getMoney(2)));
        TotalWinningsNumber.setText("Left " + CardFormatter.signedMoney(service.getTotalWinnings(1))
                + "  Right " + CardFormatter.signedMoney(service.getTotalWinnings(2)));
    }

    public void handleViewResults(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/results.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 480, 280);
        scene.getStylesheets().add(
                Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());
        ThemeChange.apply(scene);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Three Card Poker");
        ScreenFit.fit(scene);
        stage.setScene(scene);
    }

    public void handleThemeButton(ActionEvent event) {
        ThemeChange.toggle(((Node) event.getSource()).getScene());
    }
}
