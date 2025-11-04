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

    @Override
    public void addedToEngine(Engine engine) {
        // Adds the player to the engine.
        PLAYERS = engine.getEntitiesFor(Family.all(PlayerComponent.class, PositionComponent.class).get());
    }

    @Override
    public void update(float deltaTime) {
        // Clears the previous frame before drawing a new one.
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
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
//            // Draws the end text above the player if the game has been won.
//            // will be changed to the proper end screen later.
//            PositionComponent position = POSITION_MAPPER.get(PLAYERS.first());
//            BATCH.setProjectionMatrix(CAMERA.combined);
//            BATCH.begin();
//            FONT.draw(BATCH, "You Win!", position.positionX - 50, position.positionY + 60);
//            BATCH.end();
            GAME.setEndScreen();
        }
    }

    public void dispose() {
        // Disposes of these things when the game is closed.
        SHAPE_RENDERER.dispose();
        BATCH.dispose();
        FONT.dispose();
    }
}
