package com.ldts.pvs.model.entities.projectiles;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.GameEntity;
public abstract class Projectile extends GameEntity {
    protected int damage;
    protected int speed;

    public Projectile(Position position, int damage, int speed) {
        super(position);
        this.damage = damage;
        this.speed = speed;
    }

    public int getDamage() {
        return damage;
    }

    public int getSpeed() {
        return speed;
    }

    private long lastMoveTime = 0;

    @Override
    public void update(long deltaTime) {
        
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastMoveTime >= 100) {
            position = new Position(position.getX() + 1, position.getY());
            lastMoveTime = currentTime;
        }
    }
}
