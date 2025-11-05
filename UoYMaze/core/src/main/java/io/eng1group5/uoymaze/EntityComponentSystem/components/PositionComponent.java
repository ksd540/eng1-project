package io.eng1group5.uoymaze.EntityComponentSystem.components;

import com.badlogic.ashley.core.Component;

/**
 * Component that represents the current position of an entity.
 * Contains the current position on both axes.
 * Applied to any entity that may move during gameplay.
 */
public class PositionComponent implements Component {
    // Stores the position of an entity.
    public float positionX;
    public float positionY;

    /**
     * Initialises a movement component an entity using the specified initial coordinates.
     *
     * @param positionX The initial X coordinate of the entity.
     * @param positionY The initial Y coordinate of the entity.
     */
    public PositionComponent(float positionX, float positionY) {
        // Initialises the position of an entity.
        this.positionX = positionX;
        this.positionY = positionY;
    }
}
