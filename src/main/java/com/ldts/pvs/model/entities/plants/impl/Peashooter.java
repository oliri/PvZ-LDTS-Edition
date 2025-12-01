package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.RangedPlant;

public class Peashooter extends RangedPlant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 100;
    private static final long COOLDOWN = 7500; // 7.5 seconds
    private static final int ATTACK_DAMAGE = 20;
    private static final long FIRE_RATE = 1500; // 1.5 seconds

    public Peashooter(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, ATTACK_DAMAGE, FIRE_RATE);
    }
}
