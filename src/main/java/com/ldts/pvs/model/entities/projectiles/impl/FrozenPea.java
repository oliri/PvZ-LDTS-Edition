package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.projectiles.Projectile;

// Frozen pea - slows zombies on hit
public class FrozenPea extends Projectile {
    private static final int DAMAGE = 20;
    private static final int SPEED = 5;

    public FrozenPea(Position position) {
        super(position, DAMAGE, SPEED);
    }
}
