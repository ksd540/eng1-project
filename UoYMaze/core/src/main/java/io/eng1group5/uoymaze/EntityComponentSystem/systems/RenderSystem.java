package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PositionComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PlayerComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.EventOrchestrator;
import io.eng1group5.uoymaze.screens.UoYMazeGame;
import com.badlogic.gdx.graphics.Texture;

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
    private final SpriteBatch BATCH = new SpriteBatch();
    private final BitmapFont FONT = new BitmapFont();
    private final EventOrchestrator EVENTS;
    private final Texture characterSprite;
    private final Texture characterWithSeedsSprite;
    private final Texture characterGreenSprite;
    private final Texture characterGreenWithSeedsSprite;
    private final SpriteBatch player;
    private final MapCollisionSystem COLLISION;

    /**
     * Initialises the render system and all the visual components.
     *
     * @param camera The camera that the player views the game through.
     * @param mapRenderer The renderer that draws the map.
     * @param events The event orchestrator.
     * @param game The UoYMazeGame object.
     * @param collision The collision system.
     */
    public RenderSystem(OrthographicCamera camera, OrthogonalTiledMapRenderer mapRenderer, EventOrchestrator events,
                        UoYMazeGame game, MapCollisionSystem collision) {
        // Initialises all the visual components when the game is run.
        this.GAME = game;
        this.CAMERA = camera;
        this.MAP_RENDERER = mapRenderer;
        this.EVENTS = events;
        FONT.setColor(Color.YELLOW);
        FONT.getData().setScale(2f);
        characterSprite = new Texture(Gdx.files.internal("assets/sprites/Character.png"));
        characterWithSeedsSprite = new Texture(Gdx.files.internal("assets/sprites/CharacterWithSeeds.png"));
        characterGreenSprite = new Texture(Gdx.files.internal("assets/sprites/GreenCharacter.png"));
        characterGreenWithSeedsSprite = new Texture(Gdx.files.internal("assets/sprites/GreenCharacterWithSeeds.png"));
        player = new SpriteBatch();
        this.COLLISION = collision;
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

        // Specifies resolution and tile size which are used to display player sprite.
        float WORLD_WIDTH = 960f;
        float WORLD_HEIGHT = 720f;
        float TILE_SIZE = 32f;

        // Draws the player positioned in the middle of the screen.
        player.begin();
        if (COLLISION.playerHasSeeds && EVENTS.isHiddenEventActive()) {
            player.draw(characterGreenWithSeedsSprite, (WORLD_WIDTH - (TILE_SIZE * 2f)) /2f, (WORLD_HEIGHT - (TILE_SIZE * 2f)) /2f,
                TILE_SIZE * 2.1f, TILE_SIZE * 2.1f);
        } else if (COLLISION.playerHasSeeds && !EVENTS.isHiddenEventActive()) {
            player.draw(characterWithSeedsSprite, (WORLD_WIDTH - (TILE_SIZE * 2f)) /2f, (WORLD_HEIGHT - (TILE_SIZE * 2f)) /2f,
                TILE_SIZE * 2.1f, TILE_SIZE * 2.1f);
        } else if (!COLLISION.playerHasSeeds && EVENTS.isHiddenEventActive()) {
            player.draw(characterGreenSprite, (WORLD_WIDTH - (TILE_SIZE * 2f)) /2f, (WORLD_HEIGHT - (TILE_SIZE * 2f)) /2f,
                TILE_SIZE * 2.1f, TILE_SIZE * 2.1f);
        } else {
            player.draw(characterSprite, (WORLD_WIDTH - (TILE_SIZE * 2f)) /2f, (WORLD_HEIGHT - (TILE_SIZE * 2f)) /2f,
                TILE_SIZE * 2.1f, TILE_SIZE * 2.1f);
        }
        player.end();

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
        BATCH.dispose();
        FONT.dispose();
    }
}
