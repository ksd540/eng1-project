package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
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

    // Used for displaying game
    private GameOrchestrator gameOrchestrator;
    private OrthographicCamera gameCamera;
    private FillViewport gameViewport;

    // Used for displaying timer
    private Viewport timerViewport;
    private SpriteBatch timerSpriteBatch;
    private GlyphLayout glyphLayout;
    private final BitmapFont FONT;

    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    Music music;

    /**
     * Constructor
     * Creates the renderer, camera and map to create a GameOrchestrator.
     *
     * @param game The UoYMazeGame object used to manage multiple screens
     */
    public GameScreen(UoYMazeGame game) {
        this.GAME = game;

        this.FONT = new BitmapFont(Gdx.files.internal("assets/fonts/CascadiaCode25WhiteOutlined.fnt"));

        // 320x240 is NOT the resolution. Changing these values will change the amount of space visible on screen.
        // smaller viewport = more zoomed in.
        final float VIEWPORT_WIDTH = 320f;
        final float VIEWPORT_HEIGHT = 240f;

        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));

        // Creates the camera and viewport following the game
        // An orthographic camera does not change the size of the object according to its distance from the camera
        gameCamera = new OrthographicCamera();
        // The viewport allows the window to be resized so that the game always fills the screen
        gameViewport = new FillViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT, gameCamera);

        // Create camera, viewport and glyph layout for timer
        // These are separate to the game camera and viewport to allow the timer to stay the same size
        // and in the right place when the window is resized
        OrthographicCamera timerCamera = new OrthographicCamera();
        this.timerViewport = new ScreenViewport(timerCamera);
        // The glyph layout deals with the text positioning and wrapping
        // It allows the text to be redrawn in the correct place at the correct size when the screen is resized
        this.glyphLayout = new GlyphLayout();
        // The spritebatch is used to draw the timer to the screen
        timerSpriteBatch = new SpriteBatch();

        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);

        // Creates the main game orchestrator.
        gameOrchestrator = new GameOrchestrator(map, gameCamera, renderer, GAME);
    }

    /**
     * Renders the game and checks for space key, when space is pressed the game is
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
     * Renders text to the screen using UoYMaze's sprite batch.
     * Continually called while GameScreen is showing, this allows the game to be
     * animated.
     *
     * @param delta The time in seconds since the last render.
     * @param width Width of screen.
     * @param height Height of screen.
     */
    @Override
    public void render(float delta) {
        delta = Gdx.graphics.getDeltaTime();
       
        gameViewport.apply();
        gameCamera.update();
        gameOrchestrator.update(delta);
        
        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();
        
        GAME.batch.begin();
        GAME.batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
        GAME.outlinedFont.draw(GAME.batch, "press space to pause", width * 0.05f,
                height * 0.1f);
        GAME.batch.end();

        this.drawTimer();
    }

    /**
     * Draws text on the screen using the timer to display how much game time is left.
     */
    private void drawTimer() {

        // Creates the viewport
        timerViewport.apply();
        // Sets the projection matrix for the sprite batch (which effectively draws the objects on the screen)
        // This calculates the size of objects on the screen according to the camera and the viewport
        timerSpriteBatch.setProjectionMatrix(timerViewport.getCamera().combined);

        // This allows the timer to be scaled properly when the screen is resized
        glyphLayout.setText(FONT, formatTimeLeft(gameOrchestrator.getEventOrchestrator().getTimeLeft()));

        // Coordinates for timer placement
        float TIMER_PADDING = 0.9f;
        float timerX = (timerViewport.getWorldWidth() - glyphLayout.width) * TIMER_PADDING;
        float timerY = timerViewport.getWorldHeight() * TIMER_PADDING;

        timerSpriteBatch.begin();
        // Drawing the timer text to the screen at coordinates (timerX, timerY)
        FONT.draw(timerSpriteBatch, glyphLayout, timerX, timerY);
        timerSpriteBatch.end();
    }

    /**
     * Format the time left on the game timer as a string
     * Will zero-pad the seconds (e.g. 5 seconds will display as 05)
     *
     * @param timeLeft The number of seconds left on the game timer
     * @return Formatted string of form "M:S" where M is minutes and S is seconds
     */
    private String formatTimeLeft(float timeLeft) {
        int minutesLeft = (int) timeLeft / 60;
        int secondsLeft = (int) timeLeft - (minutesLeft * 60);
        return String.format("%d:%02d ", minutesLeft, secondsLeft);
    }


    /**
     * Prevent the aspect ratio from breaking when the window is resized.
     * This is achieved by updating the viewports to fix the size of the screen.
     * Called whenever the screen is resized.
     *
     * @param width Width of screen
     * @param height Height of screen
     */
    @Override
    public void resize(int width, int height) {
        gameViewport.update(width, height, true);
        timerViewport.update(width, height, true);
    }

    /**
     * Sets screen to pause screen, passing the screen that called the method.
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
        timerSpriteBatch.dispose();
    }
}
