package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class Dealer {
    private final Deck deck = new Deck();

    public Dealer() {
        deck.shuffle();
    }

    // deals 3 cards, and starts a new deck first if there are fewer than 3 left
    public ArrayList<Card> dealHand() {
        if (deck.size() < 3) {
            newDeck();
        }
        ArrayList<Card> hand = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            hand.add(deck.draw());
        }
        return hand;
    }

    // fresh shuffled 52 card deck, GameService calls this every round
    public void newDeck() {
        deck.reset();
        deck.shuffle();
    }

    public int cardsRemaining() {
        return deck.size();
    }
}