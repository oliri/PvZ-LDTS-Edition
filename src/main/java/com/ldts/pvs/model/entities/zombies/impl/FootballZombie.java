package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;

// Football zombie - fast and dangerous
public class FootballZombie extends Zombie {
    private static final int MAX_HEALTH = 500;
    private static final int DAMAGE = 2;
    private static final long MOVEMENT_DELAY = 2000; // Faster than normal zombies

    public FootballZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, MOVEMENT_DELAY);
    }
}
