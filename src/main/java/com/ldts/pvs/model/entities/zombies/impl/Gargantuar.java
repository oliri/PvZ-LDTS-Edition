package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.TankZombie;

public class Gargantuar extends TankZombie {
    private static final int MAX_HEALTH = 1800; // Boss HP
    private static final int DAMAGE = 50; // High damage
    private static final int SPEED = 1; // Slow (changed from 0.5 to avoid double-to-int conversion)
    private static final int ARMOR = 0;

    public Gargantuar(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED, ARMOR);
    }
}
