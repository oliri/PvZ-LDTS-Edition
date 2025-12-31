package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;
public class BucketZombie extends Zombie {
    private static final int MAX_HEALTH = 650;
    private static final int DAMAGE = 2;
    private static final long MOVEMENT_DELAY = 3000;

    public BucketZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, MOVEMENT_DELAY);
    }
}
