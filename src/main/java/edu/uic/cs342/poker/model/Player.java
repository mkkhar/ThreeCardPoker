package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class Player {
    private final int number;
    private ArrayList<Card> hand = new ArrayList<>();
    private int ante;
    private int pairPlus;
    private int play;
    private boolean betsPlaced;
    private boolean folded;
    private boolean decided;
    private int totalWinnings;

    public Player(int number) {
        this.number = number;
    }

    // wipes the round stuff but keeps the winnings
    public void startRound() {
        hand = new ArrayList<>();
        ante = 0;
        pairPlus = 0;
        play = 0;
        betsPlaced = false;
        folded = false;
        decided = false;
    }

    public void placeBets(int ante, int pairPlus) {
        this.ante = ante;
        this.pairPlus = pairPlus;
        this.betsPlaced = true;
    }

    // the play bet is always the same as the ante
    public void placePlay() {
        this.play = ante;
        this.decided = true;
    }

    public void fold() {
        this.folded = true;
        this.decided = true;
    }

    public void addWinnings(int amount) {
        totalWinnings += amount;
    }

    public void setHand(ArrayList<Card> hand) {
        this.hand = new ArrayList<>(hand);
    }

    // returns a copy so nothing outside can change the real hand
    public ArrayList<Card> getHand() {
        return new ArrayList<>(hand);
    }

    public int getNumber() {
        return number;
    }

    public int getAnte() {
        return ante;
    }

    public int getPairPlus() {
        return pairPlus;
    }

    public int getPlay() {
        return play;
    }

    public boolean hasPlacedBets() {
        return betsPlaced;
    }

    public boolean isFolded() {
        return folded;
    }

    public boolean hasDecided() {
        return decided;
    }

    public int getTotalWinnings() {
        return totalWinnings;
    }
}