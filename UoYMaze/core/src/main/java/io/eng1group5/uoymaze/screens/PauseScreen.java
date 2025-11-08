package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;

/**
 * The pause screen
 */
public class PauseScreen implements Screen {

    private final UoYMazeGame GAME;
    private final Texture backgroundImage;
    private final GameScreen gameScreen;

    /**
     * constructor
     *
     * @param gameScreen The screen that was paused before switching to this
     *     screen
     */
    public PauseScreen(UoYMazeGame game, GameScreen gameScreen) {
        this.GAME = game;
        this.gameScreen = gameScreen;
        backgroundImage = new Texture("assets/maps/startScreenBackground.png");
    }

    /**
     * Checks for space key press, when space key is pressed
     * switches back to the screen that was paused.
     * Automatically called when this screen is the current screen
     */
    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    GAME.setScreen(gameScreen);
                    GAME.render();
                }
                return true;
            }
        });
    }

    /**
     * Renders the background and the text on the screen
     */
    @Override
    public void render(float delta) {
        GAME.batch.begin();

        GAME.batch.draw(backgroundImage, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        GAME.boldFont.draw(GAME.batch, "Game Paused", Gdx.graphics.getWidth() * 0.33f, Gdx.graphics.getHeight() * 0.8f);
        GAME.font.draw(GAME.batch, "Press space to resume", Gdx.graphics.getWidth() * 0.3f,
                Gdx.graphics.getHeight() * 0.7f);

        GAME.batch.end();
    }

    /**
     * Resizes the assets on screen to fit on the screen 
     * when the resolution changes (e.g. fullscreened).
     * 
     * @param width Width of screen
     * @param height Height of screen
     */
    @Override
    public void resize(int width, int height) {
        GAME.batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    /**
     * Disposes any resources the screen is using to save memory
     */
    @Override
    public void hide() {
        this.dispose();
    }

    @Override
    public void dispose() {
    }

}




