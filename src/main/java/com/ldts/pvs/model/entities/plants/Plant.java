package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.Damageable;
import com.ldts.pvs.model.entities.GameEntity;

public abstract class Plant extends GameEntity implements Damageable {
    protected int health;
    protected int maxHealth;
    protected int cost;
    protected long cooldown;

    public Plant(Position position, int maxHealth, int cost, long cooldown) {
        super(position);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.cost = cost;
        this.cooldown = cooldown;
    }

    @Override
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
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
        this.alive = false;
        this.health = 0;
    }

    public int getCost() {
        return cost;
    }

    public long getCooldown() {
        return cooldown;
    }

    @Override
    public void update(long deltaTime) {
        // Default: no-op, subclasses override if needed
    }
}
