package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;

public abstract class ShortRangedPlant extends Plant {
    protected int attackDamage;
    protected long attackCooldown; // milliseconds between attacks
    protected long lastAttackTime;

    public ShortRangedPlant(Position position, int maxHealth, int cost, long cooldown, int attackDamage,
            long attackCooldown) {
        super(position, maxHealth, cost, cooldown);
        this.attackDamage = attackDamage;
        this.attackCooldown = attackCooldown;
        this.lastAttackTime = 0;
    }

    public boolean canAttack(long currentTime) {
        return (currentTime - lastAttackTime) >= attackCooldown;
    }

    public void attack(long currentTime) {
        this.lastAttackTime = currentTime;
    }

    public int getAttackDamage() {
        return attackDamage;
    }
}
