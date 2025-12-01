package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.TankZombie;

public class BucketZombie extends TankZombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 10;
    private static final int SPEED = 1;
    private static final int ARMOR = 650; // Bucket protection

    public BucketZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED, ARMOR);
    }
}
