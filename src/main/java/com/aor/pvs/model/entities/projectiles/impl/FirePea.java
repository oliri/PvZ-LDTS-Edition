package com.aor.pvs.model.entities.projectiles.impl;

import com.aor.pvs.model.arena.Position;
import com.aor.pvs.model.entities.projectiles.Projectile;

public class FirePea extends Projectile {
    private static final int DAMAGE = 40; // Double from Torchwood!
    private static final int SPEED = 5;

    public FirePea(Position position) {
        super(position, DAMAGE, SPEED);
    }
}
