package io.eng1group5.uoymaze;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.eng1group5.uoymaze.orchestrators.GameOrchestrator;

/**
 * Main class.
 * Sets up the camera, loads the tilemap and creates the GameOrchestrator, which is needed
 * to manage all the systems of the game.
 */
public class Main extends ApplicationAdapter {

    private GameOrchestrator orchestrator;

    /**
     * Called once the game starts.
     * Initialises the camera, loads the tilemap and creates the GameOrchestrator.
     */
    @Override
    public void create() {
        // Creates the camera.
        OrthographicCamera camera = new OrthographicCamera();
        final int VIEWPORT_WIDTH = 320;
        final int VIEWPORT_HEIGHT = 240;
        // 320x240 is NOT the resolution. Changing these values will change the amount of space visible on screen.
        // smaller viewport = more zoomed in.
        camera.setToOrtho(false, VIEWPORT_WIDTH, VIEWPORT_HEIGHT);
        // Loads the tilemap.
        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);
        // Creates the main game orchestrator.
        orchestrator = new GameOrchestrator(map, camera, renderer);
    }

    /**
     * Called once per frame.
     * Delegates the rendering to the GameOrchestrator
     */
    @Override
    public void render() {
        // Renders the new frame using the GameOrchestrators update method.
        float delta = Gdx.graphics.getDeltaTime();
        orchestrator.update(delta);
    }

    /**
     * Called once the game is closed.
     * Delegates disposing to the GameOrchestrator.
     */
    @Override
    public void dispose() {
        // Runs the dispose commands when the game is closed.
        orchestrator.dispose();
    }
}
