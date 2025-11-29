package com.aor.pvs.model.entities.zombies.impl;

import com.aor.pvs.model.arena.Position;
import com.aor.pvs.model.entities.zombies.Zombie;

public class BasicZombie extends Zombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 10;
    private static final int SPEED = 1;

    public BasicZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED);
    }
}
