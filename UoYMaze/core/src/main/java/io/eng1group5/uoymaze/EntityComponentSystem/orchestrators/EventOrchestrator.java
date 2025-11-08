package io.eng1group5.uoymaze.EntityComponentSystem.orchestrators;

/**
 * Handles game events triggered by the player colliding with the player.
 * Detects the triggers for these events and then applies their effects.
 */
public class EventOrchestrator {

    public String eventMessage = "";
    private boolean duckMessageActive = false; 
    private boolean gameWon = false;
    private boolean gameLost = false;
    private boolean speedBoostActive = false;
    private float speedBoostTimer = 0f;
    private float gameTimer = 300f;
    private boolean hiddenEventActive = false;
    private float hiddenEventTimer = 0f;

    /**
     * Triggers the event based on the name passed into the method.
     * @param event The name of the event that should be triggered.
     */
    public void trigger(String event) {
        // Triggers the event that ends the game when the PLAYER_WIN event is called.
        if ("PLAYER_WIN".equals(event)) {
            gameWon = true;
        }
        if ("SPEED_BOOST".equals(event)) {
            ActivateSpeedBoost();
            this.eventMessage = "You found an inhaler! Speed boost!";
        }
        if ("HIDDEN_EVENT".equals(event)) {
            ActivateHiddenEvent();
            this.eventMessage = "You ran into mould! Controls inverted!";
        }
        if ("DUCK".equals(event)) {
            this.eventMessage = "Quack! Bring me duck seeds to pass!";
            this.duckMessageActive = true;
        }
        if ("HIDE_DUCK_MESSAGE".equals(event)) {
            this.eventMessage = "";
            this.duckMessageActive = false;
        }
    }

    /**
     * Checks if the game has been won.
     * @return True if won, otherwise return false
     */
    public boolean isGameWon() {
        return gameWon;
    }

    /**
     * Checks if the game has been lost.
     * @return True if won, otherwise return false
     */
    public boolean isGameLost() {
        return gameLost;
    }

    /**
     * Returns time left in seconds
     */
    public float getTimeLeft() {
        return gameTimer;
    }

    /**
     * Checks if the speed boost event is currently active.
     * @return True if it is active, otherwise return false.
     */
    public boolean isSpeedBoostActive() {
        return speedBoostActive;
    }

    /**
     * Checks if the hidden event is currently active.
     * @return True if it is active, false otherwise.
     */
    public boolean isHiddenEventActive() {
        return hiddenEventActive;
    }

    /**
     * Activates the speed boost effect on the player character for 30 seconds.
     */
    private void ActivateSpeedBoost() {
        speedBoostActive = true;
        speedBoostTimer = 30f;
    }

    /**
     * Activates the hidden event effect on the player for 30 seconds.
     */
    private void ActivateHiddenEvent() {
        hiddenEventActive = true;
        hiddenEventTimer = 30f;
    }

    /**
     * Updates the orchestrator every frame, handling timer logic for timed events.
     * @param deltaTime The time passed since the last frame.
     */
    public void update(float deltaTime) {

        // Update game timer
        // If player has been playing for over 5 minutes, game is over
        gameTimer -= deltaTime;
        if (gameTimer < 0) {
            gameLost = true;
        }

        if (speedBoostActive) {
            speedBoostTimer -= deltaTime;
            if (speedBoostTimer <= 0f) {
                speedBoostActive = false;
                speedBoostTimer = 0f;
                // Hide the message after 30 seconds pass unless the message has changed to
                // the duck telling the player to collect the seeds.
                if (!duckMessageActive) eventMessage = "";
            }
        }
        if (hiddenEventActive) {
            hiddenEventTimer -= deltaTime;
            if (hiddenEventTimer <= 0f) {
                hiddenEventActive = false;
                hiddenEventTimer = 0f;
                // Hide the message after 30 seconds pass unless the message has changed to
                // the duck telling the player to collect the seeds.
                if (!duckMessageActive) eventMessage = "";
            }
        }
    }
}
