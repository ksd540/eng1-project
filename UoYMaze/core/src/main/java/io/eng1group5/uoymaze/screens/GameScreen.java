package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.eng1group5.uoymaze.CES.orchestrators.GameOrchestrator;

/**
 * The game screen (in which the user will play the maze game)
 */
public class GameScreen implements Screen {

    private GameOrchestrator gameOrchestrator;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    public GameScreen(UoYMazeGame game) {
        this.GAME = game;
    }

    @Override
    public void show() {
        // Automatically called when this screen becomes the current screen

        // Creates the camera.
        OrthographicCamera camera = new OrthographicCamera();
        // 320x240 is NOT the resolution. Changing these values will change the amount of space visible on screen.
        // smaller viewport = more zoomed in.
        camera.setToOrtho(false, 320, 240);
        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);
        // Creates the main game orchestrator.
        gameOrchestrator = new GameOrchestrator(map, camera, renderer);

        GAME.render();
    }

    @Override
    public void render(float delta) {
        // Renders the new frame using the GameOrchestrator's update method.
        // Continually called while GameScreen is showing.
        delta = Gdx.graphics.getDeltaTime();
        gameOrchestrator.update(delta);
    }

    @Override
    public void resize(int width, int height) {}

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
    }
}
