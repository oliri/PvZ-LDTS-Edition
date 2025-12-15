package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;

public class BasicZombie extends Zombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 10;
    private static final int SPEED = 1;

    public BasicZombie(Position position) {
        super(position,
                100, // health
                2, // damage (reduced from 10 for balanced gameplay)
                1); // speed
    }
}
