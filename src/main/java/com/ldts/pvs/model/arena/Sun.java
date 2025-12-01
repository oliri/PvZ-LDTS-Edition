package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.GameEntity;

public class Sun extends GameEntity {
    private int value = 25; // Sun value
    private long lifetime = 10000; // 10 seconds before disappearing
    private long createdTime;

    public Sun(Position position) {
        super(position);
        this.createdTime = System.currentTimeMillis();
    }

    public int getValue() {
        return value;
    }

    public boolean isExpired(long currentTime) {
        return (currentTime - createdTime) >= lifetime;
    }

    @Override
    public void update(long deltaTime) {
        // Sun slowly falls or stays in place
        // Check if expired and mark as not alive
        if (isExpired(System.currentTimeMillis())) {
            this.alive = false;
        }
    }
}
