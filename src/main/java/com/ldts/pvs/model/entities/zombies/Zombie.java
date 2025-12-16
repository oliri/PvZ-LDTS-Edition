package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.Damageable;
import com.ldts.pvs.model.entities.GameEntity;

public abstract class Zombie extends GameEntity implements Damageable {
    protected int health;
    protected int maxHealth;
    protected int damage;
    protected long movementDelay;
    protected long lastMoveTime;

    // Blocking system - zombie stops moving when eating a plant
    protected boolean blocked = false;

    // Slow effect from FrozenPea projectiles
    protected boolean slowed = false;
    protected long slowEndTime = 0;
    protected static final long SLOW_DURATION = 3000; // Slow lasts 3 seconds

    public Zombie(Position position, int maxHealth, int damage, long movementDelay) {
        super(position);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.damage = damage;
        this.movementDelay = movementDelay;
        this.lastMoveTime = System.currentTimeMillis();
    }

    @Override
    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            die();
        }
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }

    @Override
    public boolean isDead() {
        return health <= 0 || !alive;
    }

    @Override
    public void die() {
        setAlive(false);
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void update(long currentTime) {
        // Remove slow effect if expired
        if (slowed && currentTime >= slowEndTime) {
            slowed = false;
        }

        // Apply 2x movement delay when slowed
        long effectiveDelay = slowed ? movementDelay * 2 : movementDelay;

        // Only move if not blocked by a plant
        if (!blocked && currentTime - lastMoveTime >= effectiveDelay) {
            position = new Position(position.getX() - 1, position.getY());
            lastMoveTime = currentTime;
        }
    }

    // Apply slow effect from FrozenPea
    public void applySlow() {
        this.slowed = true;
        this.slowEndTime = System.currentTimeMillis() + SLOW_DURATION;
    }

    public boolean isSlowed() {
        return slowed;
    }

    // Block/unblock zombie when encountering plants
    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public boolean isBlocked() {
        return blocked;
    }
}
