package edu.uic.cs342.poker.service;

import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.logic.ThreeCardLogic;
import edu.uic.cs342.poker.model.Dealer;
import edu.uic.cs342.poker.model.Player;

import java.util.ArrayList;

public class GameService {
    public static final int STARTING_MONEY = 100;

    private final Player player1 = new Player(1);
    private final Player player2 = new Player(2);
    private final Dealer dealer = new Dealer();
    private ArrayList<Card> dealerHand = new ArrayList<>();
    private RoundResult lastResult = null;
    private int roundsPlayed = 0;

    //doesn't crash on letters anymore
    public int parseString(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    public boolean isValidAnte(int amount) {
        return amount >= 5 && amount <= 25;
    }
    public boolean isValidPairPlus(int amount) {
        return (amount >= 5 && amount <= 25) || amount == 0;
    }

    public void placeDeals(int player, int ante, int pairPlus) {
        Player p = getPlayer(player);
        if (p.hasPlacedBets() || !isValidAnte(ante) || !isValidPairPlus(pairPlus)) {
            return;
        }
        p.placeBets(ante, pairPlus);
        if (bothPLayersBet()) {
            dealCards();
        }
    }

    public boolean bothPLayersBet() {
        return player1.hasPlacedBets() && player2.hasPlacedBets();
    }


    public void bettingPhase() {}

    public void decisionPhase() {}

    public void revealPhase() {}

    public void resultPhase() {}

    private void dealCards() {
        dealer.newDeck();
        player1.setHand(dealer.dealHand());
        player2.setHand(dealer.dealHand());
        dealerHand = dealer.dealHand();
    }

    // the Play wager equals the Ante. Returns the amount, or 0 if it is not allowed right now
    public int placePlay(int playerNumber) {
        Player p = getPlayer(playerNumber);
        if (!bothPLayersBet() || p.hasDecided()) {
            return 0;
        }
        p.placePlay();
        return p.getPlay();
    }

    public boolean fold(int playerNumber) {
        Player p = getPlayer(playerNumber);
        if (!bothPLayersBet() || p.hasDecided()) {
            return false;
        }
        p.fold();
        return true;
    }

    public boolean bothPlayersDecided() {
        return player1.hasDecided() && player2.hasDecided();
    }

    public ArrayList<Card> getPlayerHand(int playerNumber) {
        return getPlayer(playerNumber).getHand();
    }

    public ArrayList<Card> getDealerHand() {
        return new ArrayList<>(dealerHand);
    }

    public int getAnte(int playerNumber) {
        return getPlayer(playerNumber).getAnte();
    }

    public int getPairPlus(int playerNumber) {
        return getPlayer(playerNumber).getPairPlus();
    }

    public int getTotalWinnings(int playerNumber) {
        return getPlayer(playerNumber).getTotalWinnings();
    }

    // the player's money: starting money plus winnings so far, minus the wagers that are
    // sitting on the table while the round is still going
    public int getMoney(int playerNumber) {
        Player p = getPlayer(playerNumber);
        int money = STARTING_MONEY + p.getTotalWinnings();
        if (lastResult == null) {
            money = money - p.getAnte() - p.getPairPlus() - p.getPlay();
        }
        return money;
    }

    // true if leaving now would throw away a round or earlier winnings
    public boolean hasActiveGame() {
        boolean betsOnTable = lastResult == null && (player1.hasPlacedBets() || player2.hasPlacedBets());
        return betsOnTable || roundsPlayed > 0;
    }

    // settles the round, updates both players' winnings and returns what the Results screen
    // shows. Calling it again for the same round gives back the same result without paying twice.
    public RoundResult resolveRound() {
        if (lastResult != null) {
            return lastResult;
        }
        if (!bothPlayersDecided()) {
            throw new IllegalStateException("Both players must Play or Fold first");
        }
        int dealerRank = ThreeCardLogic.evalHand(dealerHand);
        boolean qualifies = ThreeCardLogic.dealerQualifies(dealerHand);

        RoundResult.PlayerResult r1 = settle(player1, qualifies);
        RoundResult.PlayerResult r2 = settle(player2, qualifies);

        lastResult = new RoundResult(getDealerHand(), dealerRank,
                ThreeCardLogic.handName(dealerRank), qualifies, r1, r2);
        roundsPlayed++;
        return lastResult;
    }

    private RoundResult.PlayerResult settle(Player p, boolean dealerQualifies) {
        ArrayList<Card> hand = p.getHand();
        int rank = ThreeCardLogic.evalHand(hand);
        int comparison = ThreeCardLogic.compareHands(dealerHand, hand);

        int antePlayNet = ThreeCardLogic.antePlayNet(p.isFolded(), dealerQualifies, comparison, p.getAnte());
        int pairPlusNet = ThreeCardLogic.pairPlusNet(p.isFolded(), hand, p.getPairPlus());
        int total = antePlayNet + pairPlusNet;
        p.addWinnings(total);

        String outcome;
        if (p.isFolded()) {
            outcome = "Folded";
        } else if (!dealerQualifies) {
            outcome = "Dealer did not qualify";
        } else if (comparison == ThreeCardLogic.PLAYER_WINS) {
            outcome = "Win";
        } else if (comparison == ThreeCardLogic.DEALER_WINS) {
            outcome = "Lose";
        } else {
            outcome = "Push";
        }
        return new RoundResult.PlayerResult(p.getNumber(), hand, rank, ThreeCardLogic.handName(rank),
                p.isFolded(), outcome, antePlayNet, pairPlusNet, total, p.getTotalWinnings());
    }

    // clears wagers, hands and folds for a new round. Winnings carry over.
    public void startNextRound() {
        player1.startRound();
        player2.startRound();
        dealerHand = new ArrayList<>();
        lastResult = null;
    }

    private Player getPlayer(int playerNumber) {
        if (playerNumber == 1) {
            return player1;
        }
        if (playerNumber == 2) {
            return player2;
        }
        throw new IllegalArgumentException("Player must be 1 or 2");
    }
}
