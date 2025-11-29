package com.aor.pvs.model.entities.zombies;

import com.aor.pvs.model.arena.Position;

public abstract class SpecialZombie extends Zombie {
    public SpecialZombie(Position position, int maxHealth, int damage, int speed) {
        super(position, maxHealth, damage, speed);
    }
}
