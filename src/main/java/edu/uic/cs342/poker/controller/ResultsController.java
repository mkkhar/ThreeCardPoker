package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.Main;
import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.service.GameService;
import edu.uic.cs342.poker.service.GameSession;
import edu.uic.cs342.poker.service.RoundResult;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;
import javafx.stage.Stage;

import java.util.ArrayList;

public class ResultsController {

    @FXML private Label DealerLine;
    @FXML private Label Player1Line;
    @FXML private Label Player1Money;
    @FXML private Label Player2Line;
    @FXML private Label Player2Money;

    private final GameService service = GameSession.service();

    @FXML
    private void initialize() {
        // the round was already settled on the game screen, this just returns the same result
        RoundResult result = service.resolveRound();

        String dealerText = "Dealer: " + handText(result.dealerHand()) + "  " + result.dealerHandName();
        if (result.dealerQualifies()) {
            dealerText = dealerText + " (qualifies)";
        } else {
            dealerText = dealerText + " (does not qualify)";
        }
        DealerLine.setText(dealerText);

        showPlayer("Left", result.player1(), Player1Line, Player1Money);
        showPlayer("Right", result.player2(), Player2Line, Player2Money);
    }

    private void showPlayer(String side, RoundResult.PlayerResult r, Label line, Label money) {
        line.setText(side + ": " + handText(r.hand()) + "  " + r.handName()
                + "  Result: " + r.outcome());
        money.setText("Ante and Play " + CardFormatter.signedMoney(r.antePlayNet())
                + "   Pair Plus " + CardFormatter.signedMoney(r.pairPlusNet())
                + "   This round " + CardFormatter.signedMoney(r.totalNet())
                + "   Total " + CardFormatter.signedMoney(r.totalWinnings()));
    }

    // turns a hand into text like 10H KS 3D with the suit symbols
    private String handText(ArrayList<Card> hand) {
        String text = "";
        for (int i = 0; i < hand.size(); i++) {
            text = text + CardFormatter.shortText(hand.get(i));
            if (i < hand.size() - 1) {
                text = text + " ";
            }
        }
        return text;
    }

    public void handleContinue(ActionEvent event) throws Exception {
        // clears the bets and cards for a new round but keeps the winnings
        service.startNextRound();
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/game.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 480, 280);
        scene.getStylesheets().add(
                Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Three Card Poker");
        ScreenFit.fit(scene);
        stage.setScene(scene);
    }

    public void handleExit(ActionEvent event) {
        Platform.exit();
    }

    public void handleThemeButton(ActionEvent event) {
        ThemeChange.toggle(((Node) event.getSource()).getScene());
    }

    public void handleMainMenu(ActionEvent event) throws Exception {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Going back to the main menu ends the game and clears the winnings. Leave anyway?",
                ButtonType.YES, ButtonType.NO);
        alert.setHeaderText("Leave the game?");
        Optional<ButtonType> answer = alert.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.YES) {
            return;
        }
        GameSession.newGame();
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/welcome.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 480, 280);
        scene.getStylesheets().add(
                Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());
        ThemeChange.apply(scene);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("CS 342 - Three Card Poker");
        ScreenFit.fit(scene);
        stage.setScene(scene);
    }

}