package io.eng1group5.uoymaze.EntityComponentSystem.components;

import com.badlogic.ashley.core.Component;

public class MovementComponent implements Component {
    // Stores the velocity and movement speed of an entity.
    public float velocityX = 0f;
    public float velocityY = 0f;
    public float entitySpeed = 120f;
}
