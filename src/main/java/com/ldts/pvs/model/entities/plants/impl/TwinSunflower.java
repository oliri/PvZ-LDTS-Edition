package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.GeneratorPlant;

public class TwinSunflower extends GeneratorPlant {
    private static final int MAX_HEALTH = 50;
    private static final int COST = 150;
    private static final long COOLDOWN = 7500; // 7.5 seconds
    private static final int GENERATE_AMOUNT = 50; // Double sun!
    private static final long GENERATE_RATE = 24000; // 24 seconds

    public TwinSunflower(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, GENERATE_AMOUNT, GENERATE_RATE);
    }
}
