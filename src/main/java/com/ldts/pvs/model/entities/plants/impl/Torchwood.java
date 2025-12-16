package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.EnhancerPlant;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.projectiles.impl.Pea;
import com.ldts.pvs.model.entities.projectiles.impl.FirePea;
import com.ldts.pvs.model.entities.projectiles.impl.FrozenPea;

import java.util.ArrayList;
import java.util.List;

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

        // Use temporary lists to avoid ConcurrentModificationException
        List<Projectile> toRemove = new ArrayList<>();
        List<Projectile> toAdd = new ArrayList<>();

        // Transform projectiles passing through
        for (Projectile projectile : lane.getProjectiles()) {
            if (projectile.getPosition().getX() == position.getX() &&
                    projectile.getPosition().getY() == position.getY()) {

                // FrozenPea -> normal Pea (melt ice)
                if (projectile instanceof FrozenPea) {
                    toRemove.add(projectile);
                    toAdd.add(new Pea(projectile.getPosition()));
                }
                // Normal Pea -> FirePea (ignite)
                else if (projectile instanceof Pea && !(projectile instanceof FirePea)) {
                    toRemove.add(projectile);
                    toAdd.add(new FirePea(projectile.getPosition()));
                }
            }
        }

        // Apply transformations after iteration
        for (Projectile p : toRemove) {
            lane.removeProjectile(p);
        }
        for (Projectile p : toAdd) {
            lane.addProjectile(p);
        }
    }
}
