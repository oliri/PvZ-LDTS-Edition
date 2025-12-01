package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.ShortRangedPlant;

public class Chomper extends ShortRangedPlant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 150;
    private static final long COOLDOWN = 7500; // 7.5 seconds
    private static final int ATTACK_DAMAGE = 1600; // Instant kill
    private static final long ATTACK_COOLDOWN = 42000; // 42 seconds to digest

    public Chomper(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, ATTACK_DAMAGE, ATTACK_COOLDOWN);
    }
}
