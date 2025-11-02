package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import io.eng1group5.uoymaze.EntityComponentSystem.components.MovementComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PositionComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.components.PlayerComponent;
import io.eng1group5.uoymaze.EntityComponentSystem.orchestrators.EventOrchestrator;
import io.eng1group5.uoymaze.EntityComponentSystem.systems.MapCollisionSystem.CollisionType;

public class MovementSystem extends EntitySystem {

    private final ComponentMapper<PositionComponent> COMPONENT_MAPPER = ComponentMapper.getFor(PositionComponent.class);
    private final ComponentMapper<MovementComponent> MOVEMENT_MAPPER = ComponentMapper.getFor(MovementComponent.class);
    private ImmutableArray<Entity> ENTITY_ARRAY;
    private final MapCollisionSystem COLLISION;
    private final EventOrchestrator EVENTS;

    public MovementSystem(MapCollisionSystem collision, EventOrchestrator events) {
        // Initialises a movement system.
        this.COLLISION = collision;
        this.EVENTS = events;
    }

    @Override
    public void addedToEngine(Engine engine) {
        // Adds an array of all the entities that can move.
        ENTITY_ARRAY = engine.getEntitiesFor(Family.all(PlayerComponent.class, PositionComponent.class, MovementComponent.class).get());
    }

    @Override
    public void update(float deltaTime) {

        if (EVENTS.isGameWon()) {
            // Nothing can move if the game has already ended.
            return;
        }

        for (Entity e : ENTITY_ARRAY) {
            // Retrieves the current position of an entity.
            PositionComponent position = COMPONENT_MAPPER.get(e);
            MovementComponent movement = MOVEMENT_MAPPER.get(e);
            // Predicts the position the entity will have next frame.
            float newX = position.positionX + movement.velocityX * deltaTime;
            float newY = position.positionY + movement.velocityY * deltaTime;
            // Checks the tile properties of the tiles the entity will move to.
            CollisionType collision = COLLISION.check(newX, newY);

            if (collision == CollisionType.WALL) {
                // Wall reached, stop all movement.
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

            }
        }
    }
}
