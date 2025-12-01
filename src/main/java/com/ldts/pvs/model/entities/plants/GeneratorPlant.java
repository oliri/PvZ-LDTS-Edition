package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;

public abstract class GeneratorPlant extends Plant {
    protected int generateAmount;
    protected long generateRate; // milliseconds between generations
    protected long lastGenerateTime;

    public GeneratorPlant(Position position, int maxHealth, int cost, long cooldown, int generateAmount,
            long generateRate) {
        super(position, maxHealth, cost, cooldown);
        this.generateAmount = generateAmount;
        this.generateRate = generateRate;
        this.lastGenerateTime = 0;
    }

    public boolean canGenerate(long currentTime) {
        return (currentTime - lastGenerateTime) >= generateRate;
    }

    public int generateSun(long currentTime) {
        this.lastGenerateTime = currentTime;
        return generateAmount;
    }

    public int getGenerateAmount() {
        return generateAmount;
    }

    public long getGenerateRate() {
        return generateRate;
    }
}
