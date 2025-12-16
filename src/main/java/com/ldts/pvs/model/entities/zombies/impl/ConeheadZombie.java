package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;

// Conehead zombie - wears traffic cone for extra protection
public class ConeheadZombie extends Zombie {
    private static final int MAX_HEALTH = 370;
    private static final int DAMAGE = 2;
    private static final long MOVEMENT_DELAY = 3000;

    public ConeheadZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, MOVEMENT_DELAY);
    }
}
