package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.EnhancerPlant;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.projectiles.impl.Pea;
import com.ldts.pvs.model.entities.projectiles.impl.FirePea;
import com.ldts.pvs.model.entities.projectiles.impl.FrozenPea;

// Torchwood - transforms projectiles that pass through it
public class Torchwood extends EnhancerPlant {
    private static final int MAX_HEALTH = 200;
    private static final int COST = 175;
    private static final long COOLDOWN = 30000;

    private Lane lane;

    public Torchwood(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN, 100);
    }

    public void setLane(Lane lane) {
        this.lane = lane;
    }

    @Override
    public void update(long deltaTime) {
        if (lane == null)
            return;

        // Transform projectiles passing through
        for (Projectile projectile : lane.getProjectiles()) {
            if (projectile.getPosition().getX() == position.getX() &&
                    projectile.getPosition().getY() == position.getY()) {

                // FrozenPea -> normal Pea (melt ice)
                if (projectile instanceof FrozenPea) {
                    lane.removeProjectile(projectile);
                    lane.addProjectile(new Pea(projectile.getPosition()));
                }
                // Normal Pea -> FirePea (ignite)
                else if (projectile instanceof Pea && !(projectile instanceof FirePea)) {
                    lane.removeProjectile(projectile);
                    lane.addProjectile(new FirePea(projectile.getPosition()));
                }
            }
        }
    }
}
