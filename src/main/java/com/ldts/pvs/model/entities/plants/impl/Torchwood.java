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

        
        List<Projectile> toRemove = new ArrayList<>();
        List<Projectile> toAdd = new ArrayList<>();

        
        for (Projectile projectile : lane.getProjectiles()) {
            if (projectile.getPosition().getX() == position.getX() &&
                    projectile.getPosition().getY() == position.getY()) {

                
                if (projectile instanceof FrozenPea) {
                    toRemove.add(projectile);
                    toAdd.add(new Pea(projectile.getPosition()));
                }
                
                else if (projectile instanceof Pea && !(projectile instanceof FirePea)) {
                    toRemove.add(projectile);
                    toAdd.add(new FirePea(projectile.getPosition()));
                }
            }
        }

        
        for (Projectile p : toRemove) {
            lane.removeProjectile(p);
        }
        for (Projectile p : toAdd) {
            lane.addProjectile(p);
        }
    }
}
