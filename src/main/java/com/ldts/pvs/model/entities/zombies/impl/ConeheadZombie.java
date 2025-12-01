package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.TankZombie;

public class ConeheadZombie extends TankZombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 10;
    private static final int SPEED = 1;
    private static final int ARMOR = 180; // Cone protection

    public ConeheadZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED, ARMOR);
    }
}
