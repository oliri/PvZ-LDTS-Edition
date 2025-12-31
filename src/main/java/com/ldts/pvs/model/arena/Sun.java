package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.GameEntity;
public class Sun extends GameEntity {
    private int value = 50;
    private long lifetime = 10000; 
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
        
        if (isExpired(System.currentTimeMillis())) {
            this.alive = false;
        }
    }
}