package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import io.eng1group5.uoymaze.EntityComponentSystem.components.MovementComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PlayerComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PositionComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.EventOrchestrator;

/**
 * Handles player movement using input from the arrow keys or WASD.
 * Reads input each frame and then applies that directional movement to the entity with a PlayerComponent.
 * Diagonal movement is normalised.
 */
public class PlayerControlSystem extends EntitySystem {

    private final ComponentMapper<MovementComponent> MOVEMENT_MAPPER = ComponentMapper.getFor(MovementComponent.class);
    private ImmutableArray<Entity> ENTITIES;
    private final EventOrchestrator EVENTS;

    /**
     * Initialises the player control system.
     *
     * @param events The event orchestrator.
     */
    public PlayerControlSystem(EventOrchestrator events) {
        // Initialises a player control system which detects events.
        this.EVENTS = events;
    }

    /**
     * Called when the system is added to the engine.
     * Retrieves entities that contain the components required for movement and the PlayerComponent.
     *
     * @param engine The engine that manages entities and systems.
     */
    @Override
    public void addedToEngine(Engine engine) {
        // Adds the components to the engine so they are updated every frame.
        ENTITIES = engine.getEntitiesFor(Family.all(PlayerComponent.class, MovementComponent.class, PositionComponent.class).get());
    }

    /**
     * Updates the player's movement each frame based on player input.
     * Reads the inputted keys, normalises diagonal movement and applies this calculation to
     * the movement component.
     *
     * @param deltaTime The time since the last frame.
     */
    @Override
    public void update(float deltaTime) {

        if (EVENTS.isGameWon() || EVENTS.isGameLost()) {
            // Player has no more control after the game has ended.
            return;
        }

        for (Entity e : ENTITIES) {
            // Retrieves the movement controller in order to move the entity.
            MovementComponent movement = MOVEMENT_MAPPER.get(e);
            // Initialises the possible directions of movement.
            float directionX = 0f;
            float directionY = 0f;
            // Detects player's keyboard input. works with arrow keys and WASD.
            if (Gdx.input.isKeyPressed(Input.Keys.UP) || Gdx.input.isKeyPressed(Input.Keys.W)) {
                directionY += EVENTS.isHiddenEventActive() ? -1f : 1f;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.DOWN) || Gdx.input.isKeyPressed(Input.Keys.S)) {
                directionY -= EVENTS.isHiddenEventActive() ? -1f : 1f;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.A)) {
                directionX -= EVENTS.isHiddenEventActive() ? -1f : 1f;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D)) {
                directionX += EVENTS.isHiddenEventActive() ? -1f : 1f;
            }
            // Prevents the player from moving faster diagonally by stacking movement speed in 2 directions.
            if (directionX != 0f || directionY != 0f) {
                float length = (float) Math.sqrt(directionX * directionX + directionY * directionY);
                directionX /= length; directionY /= length;
            }
            // Applies the calculated direction to the entity to cause movement.
            movement.velocityX = directionX * movement.entitySpeed;
            movement.velocityY = directionY * movement.entitySpeed;
        }
    }
}
