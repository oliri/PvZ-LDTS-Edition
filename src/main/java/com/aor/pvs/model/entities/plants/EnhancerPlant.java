package com.aor.pvs.model.entities.plants;

import com.aor.pvs.model.arena.Position;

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
