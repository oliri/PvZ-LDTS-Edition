package com.aor.pvs.model.entities.zombies.impl;

import com.aor.pvs.model.arena.Position;
import com.aor.pvs.model.entities.zombies.TankZombie;

public class Gargantuar extends TankZombie {
    private static final int MAX_HEALTH = 1800; // Boss HP
    private static final int DAMAGE = 50; // High damage
    private static final int SPEED = 0.5; // Slow
    private static final int ARMOR = 0;

    public Gargantuar(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED, ARMOR);
    }
}
