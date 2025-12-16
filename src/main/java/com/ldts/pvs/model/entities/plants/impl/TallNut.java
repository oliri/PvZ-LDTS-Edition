package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.DefensivePlant;

// TallNut - heavy defensive wall with double health
public class TallNut extends DefensivePlant {
    private static final int MAX_HEALTH = 800;
    private static final int COST = 125;
    private static final long COOLDOWN = 30000;

    public TallNut(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN);
    }
}
