package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;

/**
 * the pause screen
 */
public class PauseScreen implements Screen {

    private final UoYMazeGame GAME;
    private final Texture backgroundImage;
    private final GameScreen pausedScreen;

    /**
     * constructor
     *
     * @param pausedScreen The screen that was paused before switching to this
     *                     screen
     */
    public PauseScreen(UoYMazeGame game, GameScreen pausedScreen) {
        this.GAME = game;
        this.pausedScreen = pausedScreen;
        backgroundImage = new Texture("UoYMaze/assets/maps/startScreenBackground.png");
    }

    /**
     * checks for space key press, when space key is pressed
     * switches back to the screen that was paused.
     * Automatically called when this screen is the current screen
     */
    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    GAME.setScreen(pausedScreen);
                    GAME.render();
                }
                return true;
            }
        });
    }

    /**
     * renders the background and the text on the screen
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

    @Override
    public void hide() {
        this.dispose();
    }

    @Override
    public void dispose() {
    }

}

