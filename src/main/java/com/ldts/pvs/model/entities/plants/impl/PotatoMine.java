package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.ShortRangedPlant;

public class PotatoMine extends ShortRangedPlant {
    private static final int MAX_HEALTH = 75;
    private static final int COST = 25;
    private static final long COOLDOWN = 30000; // 30 seconds
    private static final int ATTACK_DAMAGE = 1800; // Massive explosive damage
    private static final long ATTACK_COOLDOWN = 14000; // 14 seconds to arm

    public PotatoMine(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, ATTACK_DAMAGE, ATTACK_COOLDOWN);
    }
}
