package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.projectiles.Projectile;

// Normal pea projectile - standard damage
public class Pea extends Projectile {
    private static final int DAMAGE = 20;
    private static final int SPEED = 5;

    public Pea(Position position) {
        super(position, DAMAGE, SPEED);
    }
}
