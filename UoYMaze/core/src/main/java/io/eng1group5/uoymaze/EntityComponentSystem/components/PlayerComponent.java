package io.eng1group5.uoymaze.EntityComponentSystem.components;

import com.badlogic.ashley.core.Component;

public class PlayerComponent implements Component {

    // currently just a marker. for example, the PlayerControlSystem is only applied to entities that have the
    // PlayerComponent and the MovementComponent. would differentiate the player from other moving NPCs that
    // could be added in later development.
}
