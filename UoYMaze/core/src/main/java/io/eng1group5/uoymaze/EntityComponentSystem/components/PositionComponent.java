package io.eng1group5.uoymaze.EntityComponentSystem.components;

import com.badlogic.ashley.core.Component;

public class PositionComponent implements Component {
    // Stores the position of an entity.
    public float positionX;
    public float positionY;

    public PositionComponent(float positionX, float positionY) {
        // Initialises the position of an entity.
        this.positionX = positionX;
        this.positionY = positionY;
    }
}
