package edu.uic.cs342.poker.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class DeckDealerTest {

    // deck tests

    @Test
    void newDeckHas52Cards() {
        Deck deck = new Deck();
        Assertions.assertEquals(52, deck.size());
    }

    @Test
    void newDeckHasNoDuplicateCards() {
        ArrayList<Card> cards = new Deck().getCards();
        for (int i = 0; i < cards.size(); i++) {
            for (int j = i + 1; j < cards.size(); j++) {
                Assertions.assertNotEquals(cards.get(i), cards.get(j));
            }
        }
    }

    @Test
    void newDeckHas13CardsOfEachSuit() {
        ArrayList<Card> cards = new Deck().getCards();
        for (char suit : Deck.SUITS) {
            int count = 0;
            for (Card c : cards) {
                if (c.suit() == suit) {
                    count++;
                }
            }
            Assertions.assertEquals(13, count);
        }
    }

    @Test
    void newDeckHasFourCardsOfEachRankFromTwoToAce() {
        ArrayList<Card> cards = new Deck().getCards();
        for (int rank = 2; rank <= 14; rank++) {
            int count = 0;
            for (Card c : cards) {
                if (c.rank() == rank) {
                    count++;
                }
            }
            Assertions.assertEquals(4, count);
        }
    }

    @Test
    void drawingTakesTheTopCardOffTheDeck() {
        Deck deck = new Deck();
        ArrayList<Card> before = deck.getCards();
        Card top = before.get(before.size() - 1);
        Card drawn = deck.draw();
        Assertions.assertEquals(top, drawn);
        Assertions.assertEquals(51, deck.size());
    }

    @Test
    void drawingAllCardsEmptiesTheDeck() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) {
            deck.draw();
        }
        Assertions.assertTrue(deck.isEmpty());
        Assertions.assertEquals(0, deck.size());
    }

    @Test
    void drawingFromAnEmptyDeckThrows() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) {
            deck.draw();
        }
        try {
            deck.draw();
            Assertions.fail("should have thrown for an empty deck");
        } catch (IllegalStateException e) {
            // this is what we want
        }
    }

    @Test
    void shuffleKeepsTheSame52Cards() {
        Deck deck = new Deck();
        ArrayList<Card> original = deck.getCards();
        deck.shuffle();
        ArrayList<Card> shuffled = deck.getCards();
        Assertions.assertEquals(52, shuffled.size());
        for (Card c : original) {
            Assertions.assertTrue(shuffled.contains(c));
        }
    }

    @Test
    void shuffleChangesTheOrder() {
        Deck deck = new Deck();
        ArrayList<Card> before = deck.getCards();
        deck.shuffle();
        Assertions.assertNotEquals(before, deck.getCards());
    }

    @Test
    void resetPutsAllCardsBackAfterDrawing() {
        Deck deck = new Deck();
        deck.draw();
        deck.draw();
        deck.draw();
        deck.reset();
        Assertions.assertEquals(52, deck.size());
    }

    @Test
    void changingTheCopyDoesNotChangeTheDeck() {
        Deck deck = new Deck();
        ArrayList<Card> copy = deck.getCards();
        copy.clear();
        Assertions.assertEquals(52, deck.size());
    }

    // dealer tests

    @Test
    void dealerDealsThreeCards() {
        Dealer dealer = new Dealer();
        Assertions.assertEquals(3, dealer.dealHand().size());
    }

    @Test
    void dealingAHandUsesUpThreeCards() {
        Dealer dealer = new Dealer();
        dealer.dealHand();
        Assertions.assertEquals(49, dealer.cardsRemaining());
    }

    @Test
    void twoHandsFromTheSameDeckShareNoCards() {
        Dealer dealer = new Dealer();
        ArrayList<Card> first = dealer.dealHand();
        ArrayList<Card> second = dealer.dealHand();
        for (Card c : first) {
            Assertions.assertFalse(second.contains(c));
        }
    }

    @Test
    void newDeckGivesBackAFull52CardDeck() {
        Dealer dealer = new Dealer();
        dealer.dealHand();
        dealer.dealHand();
        dealer.newDeck();
        Assertions.assertEquals(52, dealer.cardsRemaining());
    }

    @Test
    void dealerStartsANewDeckWhenFewerThanThreeCardsAreLeft() {
        Dealer dealer = new Dealer();
        // 17 hands use 51 cards, leaving just 1
        for (int i = 0; i < 17; i++) {
            dealer.dealHand();
        }
        Assertions.assertEquals(1, dealer.cardsRemaining());
        ArrayList<Card> hand = dealer.dealHand();
        Assertions.assertEquals(3, hand.size());
        Assertions.assertEquals(49, dealer.cardsRemaining());
    }
}