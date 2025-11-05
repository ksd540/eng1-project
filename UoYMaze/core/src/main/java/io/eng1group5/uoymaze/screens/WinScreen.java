package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;

/**
 * The screen shown when the game is won.
 */
public class WinScreen implements Screen {

    private final Texture backgroundImage;
    private final String timeLeftString;
    private final int score;
    // Constant used to calculate the score, chosen arbitrarily
    private final int SCORE_CONSTANT = 7;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    /**
     * Constructor
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     * @param secondsLeft The number of seconds left on the game timer
     */
    public WinScreen(UoYMazeGame game, float secondsLeft) {
        this.GAME = game;
        this.backgroundImage = new Texture("assets/maps/startScreenBackground.png");
        this.timeLeftString = formatTimeLeft(secondsLeft);
        this.score = calculateScore(secondsLeft);

    }

    /**
     * Create screen graphic including background image and text.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        GAME.batch.begin();

        // Set background image
        GAME.batch.draw(backgroundImage, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        // Write text on top of background image
        GAME.boldFont.draw(GAME.batch, "You won!", Gdx.graphics.getWidth() * .40f,
            Gdx.graphics.getHeight() * .85f);

        GAME.font.draw(GAME.batch, "You managed to escape the maze, well done!", Gdx.graphics.getWidth() * .10f,
            Gdx.graphics.getHeight() * .65f);

        GAME.italicFont.draw(GAME.batch, String.format("You had %s left.", timeLeftString),
            Gdx.graphics.getWidth() * .10f, Gdx.graphics.getHeight() * .5f);

        GAME.italicFont.draw(GAME.batch, String.format("Your score is: %d", score), Gdx.graphics.getWidth() * .10f,
            Gdx.graphics.getHeight() * .45f);

        GAME.batch.end();
    }

    /**
     * Format the time left on the game timer into a string
     *
     * @param timeLeft The number of seconds left on the game timer
     * @return Formatted string of form "M minutes and S seconds" where M and S are integers
     */
    private String formatTimeLeft(float timeLeft) {
        int minutesLeft = (int) timeLeft / 60;
        int secondsLeft = (int) timeLeft - (minutesLeft * 60);
        return String.format("%d minutes and %d seconds", minutesLeft, secondsLeft);
    }

    /**
     * Calculates the player's score
     *
     * @param timeLeft Number of seconds left on the timer
     * @return Player's score
     */
    private int calculateScore(float timeLeft) {
        return (int) timeLeft*this.SCORE_CONSTANT;
    }

    /**
     * Prevent the aspect ratio of the text from breaking when the window is resized.
     *
     * @param width Width of screen
     * @param height Height of screen
     */
    @Override
    public void resize(int width, int height) {
        GAME.batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
    }

    @Override
    public void show() {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {}
}
