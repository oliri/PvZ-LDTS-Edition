package com.aor.pvs.model.entities.projectiles.impl;

import com.aor.pvs.model.arena.Position;
import com.aor.pvs.model.entities.projectiles.Projectile;

public class Pea extends Projectile {
    private static final int DAMAGE = 20;
    private static final int SPEED = 5;

    public Pea(Position position) {
        super(position, DAMAGE, SPEED);
    }
}
