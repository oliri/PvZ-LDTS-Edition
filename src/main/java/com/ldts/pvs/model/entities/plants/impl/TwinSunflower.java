package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.GeneratorPlant;

// TwinSunflower - generates more sun but costs more
public class TwinSunflower extends GeneratorPlant {
    private static final int MAX_HEALTH = 50;
    private static final int COST = 150;
    private static final long COOLDOWN = 7500;
    private static final int GENERATE_AMOUNT = 50;
    private static final long GENERATE_RATE = 24000;

    public TwinSunflower(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, GENERATE_AMOUNT, GENERATE_RATE);
    }
}
