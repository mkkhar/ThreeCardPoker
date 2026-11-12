package edu.uic.cs342.poker.service;

import edu.uic.cs342.poker.model.Card;

public class GameService {
    public int player1Money = 100;
    public int player2Money = 100;
    public int ante1 = 0;
    public int ante2 = 0;
    private int pairPlus1 = 0;
    private int pairPlus2 = 0;
    public int player1Decision = 0; //0 - no decision, 1 - fold, 2 - bet
    public int player2Decision = 0; //0 - no decision, 1 - fold, 2 - bet


    public int parseString(String text) {
        if (text == "") {
            return 0;
        }
        return Integer.parseInt(text);
    }
    public boolean isValidAnte(int amount) {
        return amount >= 5 && amount <= 25;
    }
    public boolean isValidPairPlus(int amount) {
        return (amount >= 5 && amount <= 25) || amount == 0;
    }

    public void placeDeals(int player, int ante, int pairPlus) {
        if (player == 1) {
            ante1 = ante;
            pairPlus1 = pairPlus;
            player1Money -= (ante + pairPlus);
        } else if (player == 2) {
            ante2 = ante;
            pairPlus2 = pairPlus;
            player2Money -= (ante + pairPlus);
        }
    }

    public boolean bothPLayersBet() {
        if (ante1 > 0 && ante2 > 0) {
            return true;
        }
        return false;
    }

    public boolean placeDeals(int player, boolean bet) {
        if (bet) {
            if (player == 1) {
                player1Money -= ante1;
            } else {
                player2Money -= ante2;
            }
            return true;
        }
        return false;
    }


    public void bettingPhase() {}

    public void decisionPhase() {}

    public void revealPhase() {}

    public void resultPhase() {}

    public int handRanking(Card card1, Card card2, Card card3) {
        int hand;
        boolean oneByOne = false;

        if ( (card1.rank()+1 == card2.rank() && card2.rank()+1 == card3.rank()) ||
                (card2.rank()+1 == card1.rank() && card1.rank()+1 == card3.rank()) ||
                (card2.rank()+1 == card3.rank() && card3.rank()+1 == card1.rank()) ||
                (card1.rank()+1 == card3.rank() && card3.rank()+1 == card2.rank()) ||
                (card3.rank()+1 == card2.rank() && card2.rank()+1 == card1.rank()) ||
                (card3.rank()+1 == card1.rank() && card1.rank()+1 == card3.rank()) ) {
            oneByOne = true;
        }

        if (card1.suit() == card2.suit() && card3.suit() == card2.suit()
                && oneByOne) {
            hand =  1; //"StraightFlush";
        } else if (card1.rank() == card2.rank() && card3.rank() == card2.rank()) {
            hand = 2; //"ThreeOfAKind";
        } else if (oneByOne) {
            hand = 3; //"Straight";
        } else if (card1.suit() == card2.suit() && card3.suit() == card2.suit()) {
            hand = 4; //"Flush";
        } else if (card1.rank() == card2.rank() || card1.rank() == card3.rank() || card2.rank() == card3.rank()) {
            hand = 5; //"Pair";
        } else {
            hand = 6; //"HighCard";
        }
        return hand;
    }

    public int pairPlusCalculation(int handRank, int bet) {
        int payout = 0;
        if (handRank == 1) {
            payout = bet * 40; //"StraightFlush";
        } else if (handRank == 2) {
            payout = bet * 30; //"ThreeOfAKind";
        } else if (handRank == 3) {
            payout = bet * 6; //"Straight";
        } else if (handRank == 4) {
            payout = bet * 3; //"Flush";
        } else if (handRank == 5) {
            payout = bet; //"Pair";
        }
        return payout;
    }
}
