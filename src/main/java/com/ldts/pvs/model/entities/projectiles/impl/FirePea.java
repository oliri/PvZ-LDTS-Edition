package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.projectiles.Projectile;

// Fire pea - created by Torchwood, deals double damage
public class FirePea extends Projectile {
    private static final int DAMAGE = 40;
    private static final int SPEED = 5;

    public FirePea(Position position) {
        super(position, DAMAGE, SPEED);
    }
}
