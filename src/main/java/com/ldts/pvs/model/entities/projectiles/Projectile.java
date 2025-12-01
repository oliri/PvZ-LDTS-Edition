package com.ldts.pvs.model.entities.projectiles;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.GameEntity;

public abstract class Projectile extends GameEntity {
    protected int damage;
    protected int speed;
    protected boolean enhanced; // Enhanced by Torchwood

    public Projectile(Position position, int damage, int speed) {
        super(position);
        this.damage = damage;
        this.speed = speed;
        this.enhanced = false;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isEnhanced() {
        return enhanced;
    }

    public void enhance(int damageBoost) {
        this.damage += (this.damage * damageBoost / 100);
        this.enhanced = true;
    }

    @Override
    public void update(long deltaTime) {
        // Move projectile right (toward zombies)
        // Subclasses can override for special behavior
    }
}
