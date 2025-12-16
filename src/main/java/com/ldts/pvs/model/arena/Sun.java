package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.GameEntity;

// Sun collectible - provides sun currency for plant costs
public class Sun extends GameEntity {
    private int value = 50;
    private long lifetime = 10000; // Disappears after 10 seconds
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
        // Mark as dead when expired
        if (isExpired(System.currentTimeMillis())) {
            this.alive = false;
        }
    }
}