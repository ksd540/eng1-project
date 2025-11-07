package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.viewport.FillViewport;

import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.GameOrchestrator;
import com.badlogic.gdx.audio.Music;

/**
 * The game screen (in which the user will play the maze game)
 */
public class GameScreen implements Screen {

    private GameOrchestrator gameOrchestrator;
    private OrthographicCamera camera;
    private FillViewport viewport;
    private SpriteBatch spriteBatch;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;
    Music music;

    /**
     * Constructor
     * also creates the renderer, camera and map to create a GameOrchestrator
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public GameScreen(UoYMazeGame game) {
        this.GAME = game;

        // 320x240 is NOT the resolution. Changing these values will change the amount
        // of space visible on screen.
        // smaller viewport = more zoomed in.
        final float VIEWPORT_WIDTH = 320f;
        final float VIEWPORT_HEIGHT = 240f;

        // Creates the camera.
        camera = new OrthographicCamera();

        viewport = new FillViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT, camera);
        spriteBatch = new SpriteBatch();

        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);

        // Creates the main game orchestrator.
        gameOrchestrator = new GameOrchestrator(map, camera, renderer, GAME);
    }

    /**
     * renders the game and checks for space key, when space is pressed the game is
     * paused.
     * Automatically called when this screen becomes the current screen
     */
    @Override
    public void show() {
      
        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));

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

        music.setLooping(true);
        music.setVolume(.4f);
        music.play();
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
        
        viewport.apply();
        camera.update();
        gameOrchestrator.update(delta);
        
        GAME.batch.begin();
        GAME.outlinedFont.draw(GAME.batch, "press space to pause", Gdx.graphics.getWidth() * 0.05f,
                Gdx.graphics.getHeight() * 0.1f);
        GAME.batch.end();
    }

    /**
     * Prevent the aspect ratio from breaking when the window is resized.
     * This is achieved by updating the viewport to fix the size of the screen.
     *
     * @param width Width of screen
     * @param height Height of screen
     */
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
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
        spriteBatch.dispose();
    }
}
