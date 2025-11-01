package io.eng1group5.uoymaze;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.eng1group5.uoymaze.orchestrators.GameOrchestrator;
import io.eng1group5.uoymaze.screens.StartScreen;
import io.eng1group5.uoymaze.screens.UoYMazeGame;

public class Main extends ApplicationAdapter {

    //private GameOrchestrator orchestrator;
    private UoYMazeGame game;

    @Override
    public void create() {
//        // Creates the camera.
//        OrthographicCamera camera = new OrthographicCamera();
//        // 320x240 is NOT the resolution. Changing these values will change the amount of space visible on screen.
//        // smaller viewport = more zoomed in.
//        camera.setToOrtho(false, 320, 240);
//        // Loads the tilemap.
//        TiledMap map = new TmxMapLoader().load("maps/maze.tmx");
//        OrthogonalTiledMapRenderer renderer = new OrthogonalTiledMapRenderer(map, 1f);
//        // Creates the main game orchestrator.
//        orchestrator = new GameOrchestrator(map, camera, renderer);
        game = new UoYMazeGame();
        game.create();
    }

//    @Override
//    public void render() {
////        // Renders the new frame using the GameOrchestrators update method.
////        float delta = Gdx.graphics.getDeltaTime();
////        orchestrator.update(delta);
//    }

    @Override
    public void dispose() {
//        // Runs the dispose commands when the game is closed.
//        orchestrator.dispose();
    }
}
