package com.aor.pvs.model.entities.plants;

import com.aor.pvs.model.arena.Position;

public abstract class DefensivePlant extends Plant {
    public DefensivePlant(Position position, int maxHealth, int cost, long cooldown) {
        super(position, maxHealth, cost, cooldown);
    }
}
