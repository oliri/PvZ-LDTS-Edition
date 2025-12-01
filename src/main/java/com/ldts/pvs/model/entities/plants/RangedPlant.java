package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;

public abstract class RangedPlant extends Plant {
    protected int attackDamage;
    protected long fireRate; // milliseconds between shots
    protected long lastShotTime;

    public RangedPlant(Position position, int maxHealth, int cost, long cooldown, int attackDamage, long fireRate) {
        super(position, maxHealth, cost, cooldown);
        this.attackDamage = attackDamage;
        this.fireRate = fireRate;
        this.lastShotTime = 0;
    }

    public boolean canShoot(long currentTime) {
        return (currentTime - lastShotTime) >= fireRate;
    }

    public void shoot(long currentTime) {
        this.lastShotTime = currentTime;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public long getFireRate() {
        return fireRate;
    }
}
