package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;

public abstract class EnhancerPlant extends Plant {
    protected int damageBoost;

    public EnhancerPlant(Position position, int maxHealth, int cost, long cooldown, int damageBoost) {
        super(position, maxHealth, cost, cooldown);
        this.damageBoost = damageBoost;
    }

    public int getDamageBoost() {
        return damageBoost;
    }
}
