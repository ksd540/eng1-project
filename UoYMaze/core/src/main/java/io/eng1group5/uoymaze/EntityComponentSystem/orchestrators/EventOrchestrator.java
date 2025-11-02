package io.eng1group5.uoymaze.EntityComponentSystem.orchestrators;

public class EventOrchestrator {

    private boolean gameWon = false;

    public void trigger(String event) {
        // Triggers the event that ends the game when the PLAYER_WIN event is called.
        if ("PLAYER_WIN".equals(event)) {
            gameWon = true;
        }
    }

    public boolean isGameWon() {
        // Checks if the game has been won.
        return gameWon;
    }
}
