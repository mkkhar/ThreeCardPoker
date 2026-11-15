package edu.uic.cs342.poker.logic;

import edu.uic.cs342.poker.model.Card;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class ThreeCardLogicTest {

    // builds a hand from three cards
    private ArrayList<Card> hand(Card a, Card b, Card c) {
        ArrayList<Card> cards = new ArrayList<>();
        cards.add(a);
        cards.add(b);
        cards.add(c);
        return cards;
    }

    // short way to make a card: card('H', 10) is the ten of hearts
    private Card card(char suit, int rank) {
        return new Card(suit, rank);
    }

    // hand classification

    @Test
    void straightFlushIsStraightFlush() {
        ArrayList<Card> h = hand(card('H', 5), card('H', 6), card('H', 7));
        Assertions.assertEquals(ThreeCardLogic.STRAIGHT_FLUSH, ThreeCardLogic.evalHand(h));
    }

    @Test
    void threeOfAKindIsThreeOfAKind() {
        ArrayList<Card> h = hand(card('C', 9), card('D', 9), card('H', 9));
        Assertions.assertEquals(ThreeCardLogic.THREE_OF_A_KIND, ThreeCardLogic.evalHand(h));
    }

    @Test
    void straightIsStraight() {
        ArrayList<Card> h = hand(card('C', 4), card('D', 5), card('H', 6));
        Assertions.assertEquals(ThreeCardLogic.STRAIGHT, ThreeCardLogic.evalHand(h));
    }

    @Test
    void straightWorksWhenCardsAreOutOfOrder() {
        ArrayList<Card> h = hand(card('C', 6), card('D', 4), card('H', 5));
        Assertions.assertEquals(ThreeCardLogic.STRAIGHT, ThreeCardLogic.evalHand(h));
    }

    @Test
    void flushIsFlush() {
        ArrayList<Card> h = hand(card('H', 2), card('H', 7), card('H', 13));
        Assertions.assertEquals(ThreeCardLogic.FLUSH, ThreeCardLogic.evalHand(h));
    }

    @Test
    void pairIsPair() {
        ArrayList<Card> h = hand(card('C', 8), card('D', 8), card('H', 13));
        Assertions.assertEquals(ThreeCardLogic.PAIR, ThreeCardLogic.evalHand(h));
    }

    @Test
    void pairIsFoundWhenThePairIsSplitUp() {
        ArrayList<Card> h = hand(card('C', 8), card('D', 13), card('H', 8));
        Assertions.assertEquals(ThreeCardLogic.PAIR, ThreeCardLogic.evalHand(h));
    }

    @Test
    void noMatchingCardsIsHighCard() {
        ArrayList<Card> h = hand(card('C', 2), card('D', 5), card('H', 13));
        Assertions.assertEquals(ThreeCardLogic.HIGH_CARD, ThreeCardLogic.evalHand(h));
    }

    @Test
    void queenKingAceIsAStraight() {
        ArrayList<Card> h = hand(card('C', 12), card('D', 13), card('H', 14));
        Assertions.assertEquals(ThreeCardLogic.STRAIGHT, ThreeCardLogic.evalHand(h));
    }

    @Test
    void aceTwoThreeIsAStraight() {
        ArrayList<Card> h = hand(card('C', 14), card('D', 2), card('H', 3));
        Assertions.assertEquals(ThreeCardLogic.STRAIGHT, ThreeCardLogic.evalHand(h));
    }

    @Test
    void kingAceTwoDoesNotWrapAround() {
        ArrayList<Card> h = hand(card('C', 13), card('D', 14), card('H', 2));
        Assertions.assertEquals(ThreeCardLogic.HIGH_CARD, ThreeCardLogic.evalHand(h));
    }

    @Test
    void aHandWithTwoCardsIsRejected() {
        ArrayList<Card> h = new ArrayList<>();
        h.add(card('C', 2));
        h.add(card('D', 3));
        try {
            ThreeCardLogic.evalHand(h);
            Assertions.fail("should have thrown for a hand with 2 cards");
        } catch (IllegalArgumentException e) {
            // this is what we want
        }
    }

    // comparing hands and tie breaking

    @Test
    void straightFlushBeatsThreeOfAKind() {
        ArrayList<Card> dealer = hand(card('C', 9), card('D', 9), card('H', 9));
        ArrayList<Card> player = hand(card('S', 5), card('S', 6), card('S', 7));
        Assertions.assertEquals(ThreeCardLogic.PLAYER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void dealerPairBeatsPlayerHighCard() {
        ArrayList<Card> dealer = hand(card('C', 3), card('D', 3), card('H', 9));
        ArrayList<Card> player = hand(card('S', 2), card('S', 7), card('H', 13));
        Assertions.assertEquals(ThreeCardLogic.DEALER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void straightBeatsFlush() {
        ArrayList<Card> dealer = hand(card('C', 4), card('D', 5), card('H', 6));
        ArrayList<Card> player = hand(card('S', 2), card('S', 7), card('S', 13));
        Assertions.assertEquals(ThreeCardLogic.DEALER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void sameCardsInDifferentSuitsIsATie() {
        ArrayList<Card> dealer = hand(card('C', 2), card('D', 5), card('H', 13));
        ArrayList<Card> player = hand(card('D', 2), card('C', 5), card('S', 13));
        Assertions.assertEquals(ThreeCardLogic.TIE, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void highCardTieIsDecidedByTheThirdCard() {
        ArrayList<Card> dealer = hand(card('C', 13), card('D', 7), card('H', 3));
        ArrayList<Card> player = hand(card('D', 13), card('C', 7), card('S', 4));
        Assertions.assertEquals(ThreeCardLogic.PLAYER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void pairsAreDecidedByTheKickerWhenThePairMatches() {
        ArrayList<Card> dealer = hand(card('C', 9), card('D', 9), card('H', 2));
        ArrayList<Card> player = hand(card('H', 9), card('S', 9), card('C', 3));
        Assertions.assertEquals(ThreeCardLogic.PLAYER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void higherPairWinsEvenWithAWorseKicker() {
        ArrayList<Card> dealer = hand(card('C', 9), card('D', 9), card('H', 13));
        ArrayList<Card> player = hand(card('C', 10), card('D', 10), card('H', 2));
        Assertions.assertEquals(ThreeCardLogic.PLAYER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    @Test
    void aceLowStraightLosesToTwoThreeFour() {
        ArrayList<Card> dealer = hand(card('C', 14), card('D', 2), card('H', 3));
        ArrayList<Card> player = hand(card('C', 2), card('D', 3), card('H', 4));
        Assertions.assertEquals(ThreeCardLogic.PLAYER_WINS, ThreeCardLogic.compareHands(dealer, player));
    }

    // pair plus payouts

    @Test
    void pairPlusStraightFlushPaysFortyToOne() {
        ArrayList<Card> h = hand(card('H', 5), card('H', 6), card('H', 7));
        Assertions.assertEquals(400, ThreeCardLogic.evalPPWinnings(h, 10));
    }

    @Test
    void pairPlusThreeOfAKindPaysThirtyToOne() {
        ArrayList<Card> h = hand(card('C', 9), card('D', 9), card('H', 9));
        Assertions.assertEquals(300, ThreeCardLogic.evalPPWinnings(h, 10));
    }

    @Test
    void pairPlusStraightPaysSixToOne() {
        ArrayList<Card> h = hand(card('C', 4), card('D', 5), card('H', 6));
        Assertions.assertEquals(60, ThreeCardLogic.evalPPWinnings(h, 10));
    }

    @Test
    void pairPlusFlushPaysThreeToOne() {
        ArrayList<Card> h = hand(card('H', 2), card('H', 7), card('H', 13));
        Assertions.assertEquals(30, ThreeCardLogic.evalPPWinnings(h, 10));
    }

    @Test
    void pairPlusPairPaysOneToOne() {
        ArrayList<Card> h = hand(card('C', 8), card('D', 8), card('H', 13));
        Assertions.assertEquals(10, ThreeCardLogic.evalPPWinnings(h, 10));
    }

    @Test
    void pairPlusHighCardPaysNothing() {
        ArrayList<Card> h = hand(card('C', 2), card('D', 5), card('H', 13));
        Assertions.assertEquals(0, ThreeCardLogic.evalPPWinnings(h, 10));
    }

    // dealer qualification and round money

    @Test
    void dealerWithQueenHighQualifies() {
        ArrayList<Card> h = hand(card('C', 2), card('D', 5), card('H', 12));
        Assertions.assertTrue(ThreeCardLogic.dealerQualifies(h));
    }

    @Test
    void dealerWithJackHighDoesNotQualify() {
        ArrayList<Card> h = hand(card('C', 2), card('D', 5), card('H', 11));
        Assertions.assertFalse(ThreeCardLogic.dealerQualifies(h));
    }

    @Test
    void dealerWithALowPairQualifies() {
        ArrayList<Card> h = hand(card('C', 2), card('D', 2), card('H', 5));
        Assertions.assertTrue(ThreeCardLogic.dealerQualifies(h));
    }

    @Test
    void playerWinsTwiceTheAnteWhenBeatingAQualifiedDealer() {
        int net = ThreeCardLogic.antePlayNet(false, true, ThreeCardLogic.PLAYER_WINS, 10);
        Assertions.assertEquals(20, net);
    }

    @Test
    void playerLosesTwiceTheAnteWhenLosingToAQualifiedDealer() {
        int net = ThreeCardLogic.antePlayNet(false, true, ThreeCardLogic.DEALER_WINS, 10);
        Assertions.assertEquals(-20, net);
    }

    @Test
    void foldingLosesTheAnteAndPairPlus() {
        ArrayList<Card> h = hand(card('C', 8), card('D', 8), card('H', 13));
        Assertions.assertEquals(-10, ThreeCardLogic.antePlayNet(true, true, ThreeCardLogic.PLAYER_WINS, 10));
        Assertions.assertEquals(-5, ThreeCardLogic.pairPlusNet(true, h, 5));
    }

    @Test
    void noMoneyChangesWhenDealerDoesNotQualify() {
        int net = ThreeCardLogic.antePlayNet(false, false, ThreeCardLogic.DEALER_WINS, 10);
        Assertions.assertEquals(0, net);
    }

    @Test
    void pairPlusLosesTheBetWhenTheHandDoesNotPay() {
        ArrayList<Card> h = hand(card('C', 2), card('D', 5), card('H', 13));
        Assertions.assertEquals(-5, ThreeCardLogic.pairPlusNet(false, h, 5));
    }

    @Test
    void noPairPlusBetMeansNoPairPlusMoney() {
        ArrayList<Card> h = hand(card('C', 8), card('D', 8), card('H', 13));
        Assertions.assertEquals(0, ThreeCardLogic.pairPlusNet(false, h, 0));
    }
}