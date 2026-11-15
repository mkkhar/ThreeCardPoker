package edu.uic.cs342.poker.model;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    public static final char[] SUITS = {'C', 'D', 'H', 'S'};

    private final ArrayList<Card> cards = new ArrayList<>();

    public Deck() {
        reset();
    }

    // puts all 52 cards back in order, not shuffled yet
    public void reset() {
        cards.clear();
        for (char suit : SUITS) {
            for (int rank = 2; rank <= 14; rank++) {
                cards.add(new Card(suit, rank));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    // takes the top card off the deck and gives it back
    public Card draw() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("The deck is empty");
        }
        return cards.remove(cards.size() - 1);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    // a copy, so nothing outside can mess with the real deck
    public ArrayList<Card> getCards() {
        return new ArrayList<>(cards);
    }
}