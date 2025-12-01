package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;

public abstract class SpecialZombie extends Zombie {
    public SpecialZombie(Position position, int maxHealth, int damage, int speed) {
        super(position, maxHealth, damage, speed);
    }
}
