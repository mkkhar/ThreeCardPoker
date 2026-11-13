package edu.uic.cs342.poker.logic;

import edu.uic.cs342.poker.model.Card;
import java.util.ArrayList;
import java.util.Arrays;

public class ThreeCardLogic {

    //what evalHand returns
    public static final int HIGH_CARD = 0;
    public static final int PAIR = 1;
    public static final int FLUSH = 2;
    public static final int STRAIGHT = 3;
    public static final int THREE_OF_A_KIND = 4;
    public static final int STRAIGHT_FLUSH = 5;

    //what compareHands returns
    public static final int TIE = 0;
    public static final int DEALER_WINS = 1;
    public static final int PLAYER_WINS = 2;

    //dealer needs a queen or better to play
    public static final int QUALIFYING_RANK = 12;

    //set this to false if A 2 3 should not count as a straight
    public static final boolean ACE_LOW_STRAIGHT = true;

    public static int evalHand(ArrayList<Card> hand) {
        checkSize(hand);
        int[] r = sortedRanks(hand);
        boolean flush = isFlush(hand);
        boolean straight = isStraight(r);

        if (flush && straight) {
            return STRAIGHT_FLUSH;
        }
        if (r[0] == r[1] && r[1] == r[2]) {
            return THREE_OF_A_KIND;
        }
        if (straight) {
            return STRAIGHT;
        }
        if (flush) {
            return FLUSH;
        }
        if (r[0] == r[1] || r[1] == r[2]) {
            return PAIR;
        }
        return HIGH_CARD;
    }

    //returns what the player wins on pair plus, or 0 if the hand does not pay
    public static int evalPPWinnings(ArrayList<Card> hand, int bet) {
        int type = evalHand(hand);
        if (type == STRAIGHT_FLUSH) {
            return bet * 40;
        }
        if (type == THREE_OF_A_KIND) {
            return bet * 30;
        }
        if (type == STRAIGHT) {
            return bet * 6;
        }
        if (type == FLUSH) {
            return bet * 3;
        }
        if (type == PAIR) {
            return bet;
        }
        return 0;
    }

    public static int compareHands(ArrayList<Card> dealer, ArrayList<Card> player) {
        int dealerType = evalHand(dealer);
        int playerType = evalHand(player);

        if (dealerType > playerType) {
            return DEALER_WINS;
        }
        if (playerType > dealerType) {
            return PLAYER_WINS;
        }

        //same type of hand, so look at the cards one by one
        int[] d = tieBreakers(dealer, dealerType);
        int[] p = tieBreakers(player, playerType);
        for (int i = 0; i < d.length; i++) {
            if (d[i] > p[i]) {
                return DEALER_WINS;
            }
            if (p[i] > d[i]) {
                return PLAYER_WINS;
            }
        }
        return TIE;
    }

    //queen high or better, and any pair or better counts too
    public static boolean dealerQualifies(ArrayList<Card> dealerHand) {
        if (evalHand(dealerHand) > HIGH_CARD) {
            return true;
        }
        int[] r = sortedRanks(dealerHand);
        return r[2] >= QUALIFYING_RANK;
    }

    //how much the ante and play wagers change the player's money this round
    public static int antePlayNet(boolean folded, boolean dealerQualifies, int comparison, int ante) {
        if (folded) {
            return -ante;
        }
        if (!dealerQualifies) {
            return 0;
        }
        if (comparison == PLAYER_WINS) {
            return 2 * ante;
        }
        if (comparison == DEALER_WINS) {
            return -2 * ante;
        }
        return 0;
    }

    //how much pair plus changes the player's money this round
    public static int pairPlusNet(boolean folded, ArrayList<Card> hand, int pairPlusBet) {
        if (pairPlusBet <= 0) {
            return 0;
        }
        if (folded) {
            return -pairPlusBet;
        }
        int won = evalPPWinnings(hand, pairPlusBet);
        if (won > 0) {
            return won;
        }
        return -pairPlusBet;
    }

    public static String handName(int type) {
        if (type == STRAIGHT_FLUSH) {
            return "Straight Flush";
        }
        if (type == THREE_OF_A_KIND) {
            return "Three of a Kind";
        }
        if (type == STRAIGHT) {
            return "Straight";
        }
        if (type == FLUSH) {
            return "Flush";
        }
        if (type == PAIR) {
            return "Pair";
        }
        return "High Card";
    }

    private static void checkSize(ArrayList<Card> hand) {
        if (hand == null || hand.size() != 3) {
            throw new IllegalArgumentException("A hand needs exactly 3 cards");
        }
    }

    //the three ranks sorted low to high, so r[0] is lowest and r[2] is highest
    private static int[] sortedRanks(ArrayList<Card> hand) {
        checkSize(hand);
        int[] r = new int[3];
        for (int i = 0; i < 3; i++) {
            r[i] = hand.get(i).rank();
        }
        Arrays.sort(r);
        return r;
    }

    private static boolean isFlush(ArrayList<Card> hand) {
        char suit = hand.get(0).suit();
        return hand.get(1).suit() == suit && hand.get(2).suit() == suit;
    }

    private static boolean isAceLowStraight(int[] r) {
        return ACE_LOW_STRAIGHT && r[0] == 2 && r[1] == 3 && r[2] == 14;
    }

    private static boolean isStraight(int[] r) {
        boolean normal = r[1] == r[0] + 1 && r[2] == r[1] + 1;
        return normal || isAceLowStraight(r);
    }

    //the numbers to compare, most important first, when both hands are the same type
    private static int[] tieBreakers(ArrayList<Card> hand, int type) {
        int[] r = sortedRanks(hand);

        if (type == STRAIGHT_FLUSH || type == STRAIGHT) {
            if (isAceLowStraight(r)) {
                return new int[]{3};
            }
            return new int[]{r[2]};
        }
        if (type == THREE_OF_A_KIND) {
            return new int[]{r[0]};
        }
        if (type == PAIR) {
            if (r[0] == r[1]) {
                return new int[]{r[0], r[2]};
            }
            return new int[]{r[1], r[0]};
        }
        //flush or high card: highest card first, then the next two
        return new int[]{r[2], r[1], r[0]};
    }
}