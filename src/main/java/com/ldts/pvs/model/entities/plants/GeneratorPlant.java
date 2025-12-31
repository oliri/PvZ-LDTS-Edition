package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.arena.Sun;
public abstract class GeneratorPlant extends Plant {
    protected int generateAmount;
    protected long generateInterval;
    protected long lastGenerateTime = 0;
    protected Arena arena;

    public GeneratorPlant(Position position, int maxHealth, int cost, long cooldown, int generateAmount,
            long generateInterval) {
        super(position, maxHealth, cost, cooldown);
        this.generateAmount = generateAmount;
        this.generateInterval = generateInterval;
    }

    public void setArena(Arena arena) {
        this.arena = arena;
        this.lastGenerateTime = System.currentTimeMillis(); 
    }

    @Override
    public void update(long deltaTime) {
        if (arena == null)
            return;

        long currentTime = System.currentTimeMillis();

        
        if (currentTime - lastGenerateTime >= generateInterval) {
            arena.addSun(new Sun(position)); 
            lastGenerateTime = currentTime;
        }
    }
}
