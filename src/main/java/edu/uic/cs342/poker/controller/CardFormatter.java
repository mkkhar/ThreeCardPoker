package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.model.Card;

public class CardFormatter {

    private static final String[] RANK_SYMBOLS =
            {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
    private static final String[] RANK_NAMES =
            {"Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
                    "Jack", "Queen", "King", "Ace"};

    // text on the card face, like 10 with a heart symbol
    public static String shortText(Card card) {
        return RANK_SYMBOLS[card.rank() - 2] + suitSymbol(card.suit());
    }

    // used for screen readers, like "Ten of Hearts"
    public static String spokenText(Card card) {
        return RANK_NAMES[card.rank() - 2] + " of " + suitName(card.suit());
    }

    public static boolean isRed(Card card) {
        return card.suit() == 'H' || card.suit() == 'D';
    }

    private static String suitSymbol(char suit) {
        if (suit == 'C') {
            return "\u2663";
        }
        if (suit == 'D') {
            return "\u2666";
        }
        if (suit == 'H') {
            return "\u2665";
        }
        return "\u2660";
    }

    private static String suitName(char suit) {
        if (suit == 'C') {
            return "Clubs";
        }
        if (suit == 'D') {
            return "Diamonds";
        }
        if (suit == 'H') {
            return "Hearts";
        }
        return "Spades";
    }

    // money with a sign, like +$20, -$15 or $0
    public static String signedMoney(int amount) {
        if (amount > 0) {
            return "+$" + amount;
        }
        if (amount < 0) {
            return "-$" + Math.abs(amount);
        }
        return "$0";
    }
}