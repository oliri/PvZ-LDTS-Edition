package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.GameEntity;

// Lawnmower - last line of defense, kills all zombies in lane
public class LawnMower extends GameEntity {
    private boolean used;
    private boolean active;

    public LawnMower(Position position) {
        super(position);
        this.used = false;
        this.active = false;
    }

    public boolean isUsed() {
        return used;
    }

    public boolean isActive() {
        return active;
    }

    public void activate() {
        if (!used) {
            this.active = true;
            this.used = true;
        }
    }

    @Override
    public void update(long deltaTime) {
        if (active) {
            // Move right across the lane
            position.setX(position.getX() + 1);

            // Remove when off-screen
            if (position.getX() > 15) {
                this.setAlive(false);
            }
        }
    }
}