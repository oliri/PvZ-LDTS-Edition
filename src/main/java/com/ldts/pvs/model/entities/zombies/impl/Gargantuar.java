package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;
public class Gargantuar extends Zombie {
    private static final int MAX_HEALTH = 3000;
    private static final int DAMAGE = 10; 
    private static final long MOVEMENT_DELAY = 6000; 

    public Gargantuar(Position position) {
        super(position, MAX_HEALTH, DAMAGE, MOVEMENT_DELAY);
    }
}
