package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.Damageable;
import com.ldts.pvs.model.entities.GameEntity;

public abstract class Zombie extends GameEntity implements Damageable {
    protected int health;
    protected int maxHealth;
    protected int damage;
    protected int speed;

    public Zombie(Position position, int maxHealth, int damage, int speed) {
        super(position);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.damage = damage;
        this.speed = speed;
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

    public int getDamage() {
        return damage;
    }

    public int getSpeed() {
        return speed;
    }

    @Override
    public void update(long deltaTime) {
        // Default: zombies move left (toward plants)
        // Subclasses can override for special behavior
    }
}
