package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;

public abstract class DefensivePlant extends Plant {
    public DefensivePlant(Position position, int maxHealth, int cost, long cooldown) {
        super(position, maxHealth, cost, cooldown);
    }
}
