package io.eng1group5.uoymaze.EntityComponentSystem.orchestrators;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.eng1group5.uoymaze.EntityComponentSystem.components.MovementComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PositionComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PlayerComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.systems.PlayerControlSystem;
import io.eng1group5.uoymaze.EntityComponentSystem.systems.MovementSystem;
import io.eng1group5.uoymaze.EntityComponentSystem.systems.RenderSystem;
import io.eng1group5.uoymaze.EntityComponentSystem.systems.MapCollisionSystem;
import io.eng1group5.uoymaze.screens.UoYMazeGame;

public class GameOrchestrator {

    private final UoYMazeGame GAME;
    private final Engine ENGINE;
    private final TiledMap MAP;
    private final OrthogonalTiledMapRenderer MAP_RENDERER;
    private final EventOrchestrator EVENTS;
    final MapCollisionSystem COLLISION;
    private final RenderSystem RENDER_SYSTEM;
    private final float TILE_SIZE = 32f;
    final float PLAYER_SIZE = TILE_SIZE * 0.8f;

    public GameOrchestrator(TiledMap map, OrthographicCamera camera, OrthogonalTiledMapRenderer mapRenderer, UoYMazeGame game) {
        // Initialises the player and all the systems required when the game first launches.
        this.GAME = game;
        this.MAP = map;
        this.MAP_RENDERER = mapRenderer;
        this.ENGINE = new Engine();
        this.EVENTS = new EventOrchestrator();
        this.COLLISION = new MapCollisionSystem(map, TILE_SIZE, PLAYER_SIZE);
        createPlayer();
        ENGINE.addSystem(new PlayerControlSystem(EVENTS));
        ENGINE.addSystem(new MovementSystem(COLLISION, EVENTS));
        this.RENDER_SYSTEM = new RenderSystem(camera, mapRenderer, EVENTS, PLAYER_SIZE, GAME);
        ENGINE.addSystem(RENDER_SYSTEM);
    }

    private void createPlayer() {
        // Creates the player entity.
        Entity player = new Entity();
        // Player spawn location can be easily changed here.
        float spawnTileX = 48;
        float spawnTileY = 2;
        // Converts the aforementioned spawn tiles into coordinates in the game map.
        // TILE_SIZE/2f centres the player on that tile.
        PositionComponent position = new PositionComponent(spawnTileX * TILE_SIZE + TILE_SIZE/2f,
            spawnTileY * TILE_SIZE + TILE_SIZE/2f);
        MovementComponent movement = new MovementComponent();
        // Assigns these components to the player.
        player.add(position);
        player.add(movement);
        player.add(new PlayerComponent());
        ENGINE.addEntity(player);
    }

    public void update(float delta) {
        // Updates the game state every frame.
        ENGINE.update(delta);
    }

    public void dispose() {
        // Triggered when the game is closed so that no processes continue.
        RENDER_SYSTEM.dispose();
        MAP.dispose();
        MAP_RENDERER.dispose();
    }

    public EventOrchestrator getEventOrchestrator() {
        return EVENTS;
    }

}
