package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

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
     * also creates the renderer, camera and map to create a GameOrchestrator
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public GameScreen(UoYMazeGame game) {
        this.GAME = game;

        // Creates the camera.
        OrthographicCamera camera = new OrthographicCamera();
        // 320x240 is NOT the resolution. Changing these values will change the amount
        // of space visible on screen.
        // smaller viewport = more zoomed in.
        camera.setToOrtho(false, 320, 240);
        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);
        // Creates the main game orchestrator.
        gameOrchestrator = new GameOrchestrator(map, camera, renderer);
    }

    /**
     * renders the game and checks for space key, when space is pressed the game is
     * paused.
     * Automatically called when this screen becomes the current screen
     */
    @Override
    public void show() {

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    pause();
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
     * also renders any text that should show on this screen.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        delta = Gdx.graphics.getDeltaTime();
        this.gameOrchestrator.update(delta);

        GAME.batch.begin();
        GAME.outlinedFont.draw(GAME.batch, "press space to pause", Gdx.graphics.getWidth() * 0.05f,
                Gdx.graphics.getHeight() * 0.1f);
        GAME.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    /**
     * sets screen to pause screen, passing the GameScreen that called the method
     */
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
