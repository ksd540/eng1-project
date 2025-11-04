package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.GameOrchestrator;

/**
 * The start screen shown at the start of the game.
 * Once space key is pressed, this screen is replaced with the game screen.
 */
public class StartScreen implements Screen {

    private GameOrchestrator gameOrchestrator;
    private final Texture backgroundImage;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    /**
     * Constructor
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public StartScreen(UoYMazeGame game) {
        this.GAME = game;
        backgroundImage = new Texture("UoYMaze/assets/maps/startScreenBackground.png");
    }

    /**
     * Listens for space key press, when this happens set current screen to game
     * screen
     * Automatically called when this screen becomes the current screen
     */
    @Override
    public void show() {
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

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    GAME.setScreen(new GameScreen(GAME, gameOrchestrator));
                    GAME.render();
                }
                return true;
            }
        });
    }

    /**
     * Create start screen graphic including background image and text.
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
        GAME.boldFont.draw(GAME.batch, "UoY Maze Escape!", Gdx.graphics.getWidth() * .30f,
                Gdx.graphics.getHeight() * .85f);

        GAME.font.draw(GAME.batch, "Escape the maze by finding Central Hall.", Gdx.graphics.getWidth() * .10f,
                Gdx.graphics.getHeight() * .65f);

        GAME.italicFont.draw(GAME.batch,
                "Remember that ducks enjoy seeds, and that the damp can make you disorientated.",
                Gdx.graphics.getWidth() * .05f, Gdx.graphics.getHeight() * .5f, Gdx.graphics.getWidth() * 0.9f,
                1, true);

        GAME.font.draw(GAME.batch, "You have 5 minutes! Press space to play.", Gdx.graphics.getWidth() * .10f,
                Gdx.graphics.getHeight() * .15f);

        GAME.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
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
    }
}
