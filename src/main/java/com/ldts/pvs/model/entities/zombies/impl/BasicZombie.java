package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;

// Basic zombie - balanced stats, serves as baseline for other zombie types
public class BasicZombie extends Zombie {
    private static final int MAX_HEALTH = 200;
    private static final int DAMAGE = 2;
    private static final long MOVEMENT_DELAY = 3000; // Move every 3 seconds

    public BasicZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, MOVEMENT_DELAY);
    }
}
