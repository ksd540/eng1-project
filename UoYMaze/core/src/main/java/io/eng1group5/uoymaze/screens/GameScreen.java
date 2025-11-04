package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.GameOrchestrator;

/**
 * The game screen (in which the user will play the maze game)
 */
public class GameScreen implements Screen {

    private GameOrchestrator gameOrchestrator;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    /**
     * Constructor
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public GameScreen(UoYMazeGame game, GameOrchestrator gameOrchestrator) {
        this.GAME = game;
        this.gameOrchestrator = gameOrchestrator;
    }

    /**
     * Creates camera, map, renderer and game orchestrator, then renders the game.
     * Automatically called when this screen becomes the current screen
     */
    @Override
    public void show() {

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    pause();
                    GAME.render();
                }
                return true;
            }
        });

        GAME.render();
    }

    /**
     * Renders the new frame using the GameOrchestrator's update method.
     * Continually called while GameScreen is showing, this allows the game to be
     * animated.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        delta = Gdx.graphics.getDeltaTime();
        this.gameOrchestrator.update(delta);
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
        GAME.setScreen(new PauseScreen(GAME, this));
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {
        gameOrchestrator.dispose();
    }
}
