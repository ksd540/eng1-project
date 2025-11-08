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
import com.badlogic.gdx.graphics.Texture;

/**
 * The game screen (in which the user will play the maze game)
 */
public class GameScreen implements Screen {

    // Used for displaying game  and background buildings
    private GameOrchestrator gameOrchestrator;
    private OrthographicCamera gameCamera;
    private FillViewport gameViewport;
    private SpriteBatch gameSpriteBatch;

    // Used for displaying text
    private Viewport textViewport;
    private SpriteBatch textSpriteBatch;
    private GlyphLayout glyphLayout;
    private final BitmapFont FONT;

    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    private Texture CentralHall;
    private Texture RonCooke;
    private Texture Nisa;
    private Texture IanWand;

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
        gameSpriteBatch = new SpriteBatch();

        // Create camera, viewport and glyph layout for timer
        // These are separate to the game camera and viewport to allow the timer and messages to stay the same size
        // and in the right place when the window is resized
        OrthographicCamera timerCamera = new OrthographicCamera();
        this.textViewport = new ScreenViewport(timerCamera);
        // The glyph layout deals with the text positioning and wrapping
        // It allows the text to be redrawn in the correct place at the correct size when the screen is resized
        this.glyphLayout = new GlyphLayout();
        // The spritebatch is used to draw the text
        textSpriteBatch = new SpriteBatch();

        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);
        //Loads the building images.
        CentralHall = new Texture(Gdx.files.internal("assets/maps/MapComponents/CentralHall.png"));
        RonCooke = new Texture(Gdx.files.internal("assets/maps/MapComponents/RonCooke.png"));
        Nisa = new Texture(Gdx.files.internal("assets/maps/MapComponents/Nisa.png"));
        IanWand = new Texture(Gdx.files.internal("assets/maps/MapComponents/IanWand.png"));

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
     * Uses the textSpriteBatch to write text to the screen that stays stationary. For the ease
     * of the programmer, the parameters drawFromLeft and drawFromTop can be changed to
     * make it easier to draw text nearer to different sides of the screen. For example, leaving
     * both as true will make (0, 0) the top left corner, while both as false will make (0, 0) the
     * bottom right corner instead.
     * @param text Text that should be drawn to screen
     * @param FONT Font used
     * @param textPadding How much padding the text should have
     * @param xPosition
     * @param yPosition
     * @param drawFromLeft Is x = 0 the left of the screen? true = yes and false = no, it is the right of the screen
     * @param drawFromTop  Is y = 0 the top of the screen? true = yes and false = no, it is the bottom of the screen
     */
    private void writeTextToScreen(String text, BitmapFont FONT, float textPadding, float xPosition,
                                         float yPosition, boolean drawFromLeft, boolean drawFromTop) {
        textViewport.apply();
        // Sets the projection matrix for the sprite batch (which effectively draws the objects on the screen)
        // This calculates the size of objects on the screen according to the camera and the viewport
        textSpriteBatch.setProjectionMatrix(textViewport.getCamera().combined);

        // This allows the timer to be scaled properly when the screen is resized
        glyphLayout.setText(FONT, formatTimeLeft(gameOrchestrator.getEventOrchestrator().getTimeLeft()));

        // Coordinates for timer placement.
        // The variables drawFromLeft and drawFromTop can be used to more easily write text nearer to
        // different edges of the screen.
        xPosition = (drawFromLeft) ? glyphLayout.width * textPadding - xPosition :
                                (textViewport.getWorldWidth() - glyphLayout.width) * textPadding - xPosition;
        yPosition = (drawFromTop) ? textViewport.getWorldHeight() * textPadding - yPosition :
                                (textViewport.getWorldHeight() - glyphLayout.height) * textPadding - yPosition;

        textSpriteBatch.begin();
        // Drawing the timer text to the screen at coordinates (timerX, timerY)
        FONT.draw(textSpriteBatch, text, xPosition, yPosition);
        textSpriteBatch.end();
    }

    /**
     * Writes message to screen with information about triggered event.
     * @param eventMessage Message containing event information to write,
     */
    public void writeEventMessage(String eventMessage) {
        this.writeTextToScreen(eventMessage, FONT, 0.2f, 10f, 10f, true, true);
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

        this.drawBuildings();
        String eventMessage = gameOrchestrator.getEventMessage();
        if(!eventMessage.isEmpty()) this.writeEventMessage(eventMessage);
        this.drawTimer();
      
        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();
        
        GAME.batch.begin();
        GAME.batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
        GAME.outlinedFont.draw(GAME.batch, "press space to pause", width * 0.05f,
                height * 0.1f);
        GAME.batch.end();
    }

    /**
     * Draws buildings on the map.
     * This uses the gameSpriteBatch to avoid resizing issues.
     */
    public void drawBuildings() {

        gameViewport.apply();
        // Sets the projection matrix for the sprite batch (which effectively draws the objects on the screen)
        // This calculates the size of objects on the screen according to the camera and the viewport
        gameSpriteBatch.setProjectionMatrix(gameViewport.getCamera().combined);

        // Full map size is 1600x1600. Building positions based off map.
        gameSpriteBatch.begin();
        gameSpriteBatch.draw(CentralHall, 1290f, 1470f);
        gameSpriteBatch.draw(RonCooke, 1000f, 70f, 288f, 192f);
        gameSpriteBatch.draw(Nisa, 420f, 704f);
        gameSpriteBatch.draw(IanWand, 20f, 1445f, 384f, 256f);
        gameSpriteBatch.end();
    }

    /**
     * Draws text on the screen using the timer to display how much game time is left.
     */
     private void drawTimer() {
        String timeRemaining = formatTimeLeft(gameOrchestrator.getEventOrchestrator().getTimeLeft());
        writeTextToScreen(timeRemaining, FONT, 0.9f, 0, 0, false, true);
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
        textViewport.update(width, height, true);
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
        textSpriteBatch.dispose();
    }
}
