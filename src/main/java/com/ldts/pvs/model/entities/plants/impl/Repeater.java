package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.RangedPlant;

public class Repeater extends RangedPlant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 200;
    private static final long COOLDOWN = 7500; // 7.5 seconds
    private static final int ATTACK_DAMAGE = 20;
    private static final long FIRE_RATE = 1500; // 1.5 seconds (shoots 2 in succession)

    public Repeater(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, ATTACK_DAMAGE, FIRE_RATE);
    }
}
