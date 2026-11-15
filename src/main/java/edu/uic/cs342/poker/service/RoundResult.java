package edu.uic.cs342.poker.service;

import edu.uic.cs342.poker.model.Card;

import java.util.ArrayList;

// holds everything the Results screen needs to show about one finished round
public record RoundResult(
        ArrayList<Card> dealerHand,
        int dealerRank,
        String dealerHandName,
        boolean dealerQualifies,
        PlayerResult player1,
        PlayerResult player2) {

    public record PlayerResult(
            int playerNumber,
            ArrayList<Card> hand,
            int handRank,
            String handName,
            boolean folded,
            String outcome,
            int antePlayNet,
            int pairPlusNet,
            int totalNet,
            int totalWinnings) {
    }
}