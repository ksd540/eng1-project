package io.eng1group5.uoymaze.EntityComponentSystem.components;

import com.badlogic.ashley.core.Component;

/**
 * Component that stores the movement data for an entity.
 * Contains an entity's velocity on both axes, and it's default movement speed.
 * Used by systems that affect movement of any entity.
 */
public class MovementComponent implements Component {
    // Stores the velocity and movement speed of an entity.
    public float velocityX = 0f;
    public float velocityY = 0f;
    public float entitySpeed = 120f;
}
