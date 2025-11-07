package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PositionComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PlayerComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.EventOrchestrator;
import io.eng1group5.uoymaze.screens.UoYMazeGame;

/**
 * Renders all the visual elements of the game.
 * Draws the tilemap, player entity, the camera tracking and any text that is displayed
 */
public class RenderSystem extends EntitySystem {

    private final UoYMazeGame GAME;
    private final ComponentMapper<PositionComponent> POSITION_MAPPER = ComponentMapper.getFor(PositionComponent.class);
    private ImmutableArray<Entity> PLAYERS;
    private final OrthographicCamera CAMERA;
    private final OrthogonalTiledMapRenderer MAP_RENDERER;
    private final ShapeRenderer SHAPE_RENDERER = new ShapeRenderer();
    private final SpriteBatch BATCH = new SpriteBatch();
    private final BitmapFont FONT = new BitmapFont();
    private final EventOrchestrator EVENTS;
    private final float PLAYER_SIZE;

    /**
     * Initialises the render system and all the visual components.
     *
     * @param camera The camera that the player views the game through.
     * @param mapRenderer The renderer that draws the map.
     * @param events The event orchestrator.
     * @param playerSize The size of the player entity.
     * @param game The UoYMazeGame object.
     */
    public RenderSystem(OrthographicCamera camera, OrthogonalTiledMapRenderer mapRenderer, EventOrchestrator events,
                        float playerSize, UoYMazeGame game) {
        // Initialises all the visual components when the game is run.
        this.GAME = game;
        this.CAMERA = camera;
        this.MAP_RENDERER = mapRenderer;
        this.EVENTS = events;
        this.PLAYER_SIZE = playerSize;
        FONT.setColor(Color.YELLOW);
        FONT.getData().setScale(2f);
    }

    /**
     * Called when the system is added to the engine.
     * Retrieves the player entity in order to track it with the camera.
     *
     * @param engine The engine that manages entities and systems.
     */
    @Override
    public void addedToEngine(Engine engine) {
        // Adds the player to the engine.
        PLAYERS = engine.getEntitiesFor(Family.all(PlayerComponent.class, PositionComponent.class).get());
    }

    /**
     * Updates the rendering system each frame.
     * Clears the previous frame, updates the camera, renders the tilemap, draws the player and shows text.
     *
     * @param deltaTime The time since the last frame.
     */
    @Override
    public void update(float deltaTime) {
        // Clears the previous frame before drawing a new one. Does this by filling the screen with green.
        // The float values are the RGB value of the green colour. values can only be between 0 and 1.
        Gdx.gl.glClearColor(0.133f, 0.694f, 0.298f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        // Makes the camera follow the player.
        if (PLAYERS.size() > 0) {

            PositionComponent playerPosition = POSITION_MAPPER.get(PLAYERS.first());
            CAMERA.position.set(playerPosition.positionX, playerPosition.positionY, 0);
        }
        // Updates the camera.
        CAMERA.update();
        MAP_RENDERER.setView(CAMERA);
        // Renders map.
        MAP_RENDERER.render();
        // Prepares the shape renderer to draw the player square.
        SHAPE_RENDERER.setProjectionMatrix(CAMERA.combined);
        SHAPE_RENDERER.begin(ShapeRenderer.ShapeType.Filled);
        SHAPE_RENDERER.setColor(Color.BLUE);
        // Draws the player, which is currently just a blue square. will be changed to a sprite later.
        for (Entity e : PLAYERS) {

            PositionComponent pos = POSITION_MAPPER.get(e);
            SHAPE_RENDERER.rect(pos.positionX - PLAYER_SIZE /2f, pos.positionY - PLAYER_SIZE /2f, PLAYER_SIZE, PLAYER_SIZE);
        }
        SHAPE_RENDERER.end();

        if (EVENTS.isGameWon() && PLAYERS.size() > 0) {
            GAME.setWinScreen(EVENTS.getTimeLeft());
        } else if (EVENTS.isGameLost() && PLAYERS.size() > 0) {
            GAME.setLoseScreen();
        }
    }

    /**
     * Disposes of any leftover processes once the game is closed.
     * Prevents memory leaks.
     */
    public void dispose() {
        // Disposes of these things when the game is closed.
        SHAPE_RENDERER.dispose();
        BATCH.dispose();
        FONT.dispose();
    }
}
