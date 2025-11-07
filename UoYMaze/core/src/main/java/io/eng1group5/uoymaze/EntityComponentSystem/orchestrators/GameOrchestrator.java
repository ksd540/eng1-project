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

/**
 * Manages the crucial systems of the game including map and player loading, rendering and collision.
 */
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


    /**
     * Creates the game orchestrator and initialises other essential systems.
     * @param map The tilemap used as the game's map.
     * @param camera The camera that the game is viewed from.
     * @param mapRenderer The renderer that displays the map every frame.
     * @param game The UoYMazeGame object.
     */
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

    public EventOrchestrator getEventOrchestrator() {
        return EVENTS;
    }

    /**
     * Creates the player entity and assigns the required position and movement components.
     * The spawn location is decided by the spawnTile variables.
     */
    private void createPlayer() {
        // Creates the player entity.
        Entity player = new Entity();
        // Player spawn location can be easily changed here.
        float spawnTileX = 1;
        float spawnTileY = 1;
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

    /**
     * Getter method for eventMessage in EventOrchestrator. eventMessage will be
     * a message with information about an event, such as temporary speed boost
     * If no event is active, eventMessage is the empty string.
     * @return Empty string if no event triggered, otherwise a message with information about
     * the triggered event.
     */
    public String getEventMessage() {
        if (!this.EVENTS.eventMessage.isEmpty()) {
            System.out.println(this.EVENTS.eventMessage);
        }
        return this.EVENTS.eventMessage;
    }


    /**
     * Updates the game engine logic every frame so that everything continues to run.
     *
     * @param deltaTime The time since the last frame.
     */
    public void update(float deltaTime) {
        ENGINE.update(deltaTime);
        EVENTS.update(deltaTime);
    }

    /**
     * Disposes of all systems and resources when the game is closed so no memory leaks remain.
     */
    public void dispose() {
        RENDER_SYSTEM.dispose();
        MAP.dispose();
        MAP_RENDERER.dispose();
    }

}
