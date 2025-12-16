package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.RangedPlant;
import com.ldts.pvs.model.entities.projectiles.impl.FrozenPea;

// SnowPea - shoots frozen projectiles that slow zombies
public class SnowPea extends RangedPlant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 175;
    private static final long COOLDOWN = 7500;
    private static final int ATTACK_DAMAGE = 20;
    private static final long FIRE_RATE = 1500;

    public SnowPea(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, ATTACK_DAMAGE, FIRE_RATE);
    }

    @Override
    public void update(long deltaTime) {
        long currentTime = System.currentTimeMillis();

        if (lane != null && !lane.getZombies().isEmpty() && canShoot(currentTime)) {
            Position projectilePos = new Position(position.getX() + 1, position.getY());
            FrozenPea projectile = new FrozenPea(projectilePos);
            lane.addProjectile(projectile);
            shoot(currentTime);
        }
    }
}
