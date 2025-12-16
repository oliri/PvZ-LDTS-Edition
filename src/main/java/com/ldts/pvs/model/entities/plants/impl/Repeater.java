package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.RangedPlant;
import com.ldts.pvs.model.entities.projectiles.impl.Pea;

// Repeater - shoots 2 peas in quick succession
public class Repeater extends RangedPlant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 200;
    private static final long COOLDOWN = 7500;
    private static final int ATTACK_DAMAGE = 20;
    private static final long FIRE_RATE = 1500;

    private int shotCount = 0;

    public Repeater(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, ATTACK_DAMAGE, FIRE_RATE);
    }

    @Override
    public void update(long deltaTime) {
        long currentTime = System.currentTimeMillis();

        if (lane != null && !lane.getZombies().isEmpty()) {
            if (canShoot(currentTime)) {
                Position projectilePos = new Position(position.getX() + 1, position.getY());
                Pea projectile = new Pea(projectilePos);
                lane.addProjectile(projectile);
                shotCount++;

                // After 2 shots, reset for next cycle
                if (shotCount >= 2) {
                    shoot(currentTime);
                    shotCount = 0;
                } else {
                    // Quick second shot (150ms delay)
                    lastShotTime = currentTime - (fireRate - 150);
                }
            }
        }
    }
}
