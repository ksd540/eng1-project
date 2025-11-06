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
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    /**
     * Constructor
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public WinScreen(UoYMazeGame game) {
        this.GAME = game;
        backgroundImage = new Texture("assets/maps/startScreenBackground.png");
    }

    @Override
    public void show() {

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

        GAME.italicFont.draw(GAME.batch, "You had [time] minutes left.",
            Gdx.graphics.getWidth() * .10f, Gdx.graphics.getHeight() * .5f);

        GAME.italicFont.draw(GAME.batch, "Your score is: ", Gdx.graphics.getWidth() * .10f,
            Gdx.graphics.getHeight() * .45f);

        GAME.batch.end();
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
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {}
}
