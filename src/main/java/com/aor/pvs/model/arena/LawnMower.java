package com.aor.pvs.model.arena;

import com.aor.pvs.model.entities.GameEntity;

public class LawnMower extends GameEntity {
    private boolean used;
    private boolean active;
    private int speed = 5; // Fast movement when activated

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
        if (active && alive) {
            // Move lawnmower to the right
            position.setX(position.getX() + speed);

            // Lawnmower disappears when it reaches the end
            if (position.getX() > 10) {
                this.alive = false;
                this.active = false;
            }
        }
    }

    public int getSpeed() {
        return speed;
    }
}
