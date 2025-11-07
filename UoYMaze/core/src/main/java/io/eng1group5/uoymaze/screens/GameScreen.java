package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.viewport.FillViewport;

import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.GameOrchestrator;
import com.badlogic.gdx.audio.Music;

/**
 * The game screen (in which the user will play the maze game)
 */
public class GameScreen implements Screen {

    private GameOrchestrator gameOrchestrator;
    private OrthographicCamera camera;
    private FillViewport viewport;
    private SpriteBatch timerSpriteBatch;
    private final BitmapFont FONT;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;
    Music music;

    //Variables
    private SpriteBatch timerBatch;
    private OrthographicCamera timerCamera;
    private Viewport timerViewport;

    /**
     * Constructor
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public GameScreen(UoYMazeGame game) {
        this.GAME = game;
        this.FONT = new BitmapFont(Gdx.files.internal("assets/fonts/CascadiaCode25WhiteOutlined.fnt"));

    }

    /**
     * Creates camera, map, renderer and game orchestrator, then renders the game.
     * Automatically called when this screen becomes the current screen
     */
    @Override
    public void show() {

        // 320x240 is NOT the resolution. Changing these values will change the amount of space visible on screen.
        // smaller viewport = more zoomed in.
        final float VIEWPORT_WIDTH = 320f;
        final float VIEWPORT_HEIGHT = 240f;

        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));

        // Creates the camera.
        camera = new OrthographicCamera();

        viewport = new FillViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT, camera);
        timerSpriteBatch = new SpriteBatch();

        //In create method
        this.timerCamera = new OrthographicCamera();
        this.timerViewport = new ScreenViewport(timerCamera);
        this.timerBatch = new SpriteBatch();

        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);

        // Creates the main game orchestrator.
        gameOrchestrator = new GameOrchestrator(map, camera, renderer, GAME);

        GAME.render();

        music.setLooping(true);
        music.setVolume(.4f);
        //music.play();
    }

    /**
     * Renders the new frame using the GameOrchestrator's update method.
     * Continually called while GameScreen is showing, this allows the game to be animated.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        delta = Gdx.graphics.getDeltaTime();
        viewport.apply();
        camera.update();
        gameOrchestrator.update(delta);

        float worldW = viewport.getWorldWidth();
        float worldH = viewport.getWorldHeight();

//        this.drawTimer(worldW, worldH);
        timerViewport.apply();

        float x = timerViewport.getWorldWidth();
        float y = timerViewport.getWorldHeight();

        timerBatch.begin();

        FONT.draw(timerBatch, formatTimeLeft(gameOrchestrator.getEventOrchestrator().getTimeLeft()), x,y);
        timerBatch.end();
    }

    /**
     * Format the time left on the game timer into a string
     *
     * @param timeLeft The number of seconds left on the game timer
     * @return Formatted string of form "M:S" where M is minutes and S is seconds
     */
    private String formatTimeLeft(float timeLeft) {
        int minutesLeft = (int) timeLeft / 60;
        int secondsLeft = (int) timeLeft - (minutesLeft * 60);
        return String.format("%d:%d ", minutesLeft, secondsLeft);
    }

    private void drawTimer(float width, float height) {
        timerSpriteBatch.begin();
        FONT.draw(timerSpriteBatch, formatTimeLeft(gameOrchestrator.getEventOrchestrator().getTimeLeft()),
            width*2.7f, height*2.9f);
        timerSpriteBatch.end();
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
        timerViewport.update(width, height, true);
//        this.drawTimer(width, height);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {
        gameOrchestrator.dispose();
        //spriteBatch.dispose();
    }
}
