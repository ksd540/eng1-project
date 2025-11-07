package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import io.eng1group5.uoymaze.EntityComponentSystem.components.MovementComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PositionComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PlayerComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.EventOrchestrator;
import io.eng1group5.uoymaze.EntityComponentSystem.systems.MapCollisionSystem.CollisionType;

/**
 * Handles the movement logic for every entity in the game engine.
 * Updates each entity's velocity and checks for game events each frame.
 */
public class MovementSystem extends EntitySystem {

    private final ComponentMapper<PositionComponent> COMPONENT_MAPPER = ComponentMapper.getFor(PositionComponent.class);
    private final ComponentMapper<MovementComponent> MOVEMENT_MAPPER = ComponentMapper.getFor(MovementComponent.class);
    private ImmutableArray<Entity> ENTITY_ARRAY;
    private final MapCollisionSystem COLLISION;
    private final EventOrchestrator EVENTS;

    /**
     * Initialises a movement system with the collision system and event orchestrator.
     *
     * @param collision The collision system that detects walls and interactive tiles.
     * @param events The event orchestrator that manages events triggered by collisions.
     */
    public MovementSystem(MapCollisionSystem collision, EventOrchestrator events) {
        // Initialises a movement system.
        this.COLLISION = collision;
        this.EVENTS = events;
    }

    /**
     * Called when this system is added to the engine.
     * Gathers all entities that have a PositionComponent and MovementComponent.
     *
     * @param engine The game engine that manages all entities and systems.
     */
    @Override
    public void addedToEngine(Engine engine) {
        // Adds an array of all the entities that can move.
        ENTITY_ARRAY = engine.getEntitiesFor(Family.all(PlayerComponent.class, PositionComponent.class, MovementComponent.class).get());
    }

    /**
     * Updates all entities movement every frame.
     * Calculate what their new positions will be and checks for special events.
     *
     * @param deltaTime The time since the last frame.
     */
    @Override
    public void update(float deltaTime) {

        if (EVENTS.isGameWon() || EVENTS.isGameLost()) {
            // Nothing can move if the game has already ended.
            return;
        }

        for (Entity e : ENTITY_ARRAY) {
            // Retrieves the current position of an entity.
            PositionComponent position = COMPONENT_MAPPER.get(e);
            MovementComponent movement = MOVEMENT_MAPPER.get(e);
            // Predicts the position the entity will have next frame.
            float speedBoost = EVENTS.isSpeedBoostActive() ? 1.6f : 1f;
            float newX = position.positionX + movement.velocityX * speedBoost * deltaTime;
            float newY = position.positionY + movement.velocityY * speedBoost * deltaTime;
            // Checks the tile properties of the tiles the entity will move to.
            CollisionType collision = COLLISION.checkForCollision(newX, newY);

            if (collision == CollisionType.WALL || collision == CollisionType.DUCK) {
                // Wall reached, stop all movement.
                if (collision == CollisionType.DUCK) EVENTS.trigger("DUCK");
                movement.velocityX = 0f;
                movement.velocityY = 0f;
            }
            else {
        
                // Continues movement as a wall was not encountered.
                position.positionX = newX;
                position.positionY = newY;

                if (collision == CollisionType.END_DOOR) {
                    // End door reached so trigger the PLAYER_WIN event.
                    EVENTS.trigger("PLAYER_WIN");
                }
                if (collision == CollisionType.DUCK_NO_COLLISION) {
                    EVENTS.trigger("HIDE_DUCK_MESSAGE");
                }
                if (collision == CollisionType.INHALER) {
                    // End door reached so trigger the PLAYER_WIN event.
                    EVENTS.trigger("SPEED_BOOST");
                }
                if (collision == CollisionType.HIDDEN) {
                    // End door reached so trigger the PLAYER_WIN event.
                    EVENTS.trigger("HIDDEN_EVENT");
                }

            }
        }
    }
}
