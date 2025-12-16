package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.DefensivePlant;

// WallNut - defensive wall to block zombies
public class WallNut extends DefensivePlant {
    private static final int MAX_HEALTH = 400;
    private static final int COST = 50;
    private static final long COOLDOWN = 30000;

    public WallNut(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN);
    }
}
