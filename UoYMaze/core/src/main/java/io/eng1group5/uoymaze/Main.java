package io.eng1group5.uoymaze;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import io.eng1group5.uoymaze.orchestrators.GameOrchestrator;

public class Main extends ApplicationAdapter {
    private GameOrchestrator orchestrator;
    private OrthographicCamera camera;
    private ExtendViewport extendViewport;
    private SpriteBatch spriteBatch;

    @Override
    public void create() {
        final float VIEWPORT_WIDTH = 320f;
        final float VIEWPORT_HEIGHT = 240f;
        camera = new OrthographicCamera();
        extendViewport = new ExtendViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT, camera);

        spriteBatch = new SpriteBatch();

        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);

        orchestrator = new GameOrchestrator(map, camera, renderer);
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        extendViewport.apply();
        camera.update();
        orchestrator.update(delta);
    }

    @Override
    public void resize(int width, int height) {
        extendViewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        orchestrator.dispose();
        spriteBatch.dispose();
    }
}
