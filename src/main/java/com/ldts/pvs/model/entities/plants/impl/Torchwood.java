package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.EnhancerPlant;

public class Torchwood extends EnhancerPlant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 175;
    private static final long COOLDOWN = 7500; // 7.5 seconds
    private static final int DAMAGE_BOOST = 100; // +100% damage

    public Torchwood(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, DAMAGE_BOOST);
    }
}
