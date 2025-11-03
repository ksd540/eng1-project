package io.eng1group5.uoymaze;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.viewport.FillViewport;

import io.eng1group5.uoymaze.orchestrators.GameOrchestrator;

public class Main extends ApplicationAdapter {
    private GameOrchestrator orchestrator;
    private OrthographicCamera camera;
    private FillViewport viewport;
    private SpriteBatch spriteBatch;

    @Override
    public void create() {
        final float VIEWPORT_WIDTH = 320f;
        final float VIEWPORT_HEIGHT = 240f;
        // 320x240 is NOT the resolution. Changing these values will change the amount of space visible on screen.
        // smaller viewport = more zoomed in.

        camera = new OrthographicCamera();
        viewport = new FillViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT, camera);

        spriteBatch = new SpriteBatch();

        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);

        // Creates the main game orchestrator.
        orchestrator = new GameOrchestrator(map, camera, renderer);
    }

    @Override
    public void render() {
        // Renders the new frame using the GameOrchestrator's update method.
        float delta = Gdx.graphics.getDeltaTime();
        viewport.apply();
        camera.update();
        orchestrator.update(delta);
    }

    @Override
    public void resize(int width, int height) {
        // Always make the viewport update to fix the size of the screen.
        // This prevents the aspect ratio from breaking when the window is resized.
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        orchestrator.dispose();
        spriteBatch.dispose();
    }
}
