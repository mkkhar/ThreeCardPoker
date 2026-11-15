package edu.uic.cs342.poker.service;

public class GameSession {

    // every screen has its own controller, so if each one made its own
    // GameService the game would reset when we switch screens. this keeps
    // one shared copy so the game screen and results screen see the same round
    private static GameService service = new GameService();

    public static GameService service() {
        return service;
    }

    // starts a brand new game (back to $100 each, winnings cleared)
    public static void newGame() {
        service = new GameService();
    }
}