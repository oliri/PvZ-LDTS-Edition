package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.projectiles.Projectile;

public class FrozenPea extends Projectile {
    private static final int DAMAGE = 20;
    private static final int SPEED = 5;
    private static final int SLOW_DURATION = 10000; // 10 seconds slow

    public FrozenPea(Position position) {
        super(position, DAMAGE, SPEED);
    }

    public int getSlowDuration() {
        return SLOW_DURATION;
    }
}
