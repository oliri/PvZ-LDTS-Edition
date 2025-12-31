package com.ldts.pvs.controller;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.LawnMower;
import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.zombies.Zombie;

import java.util.List;
import java.util.ArrayList;

public class CollisionController {

    public void checkCollisions(Lane lane) {
        checkProjectileZombieCollisions(lane);
        checkZombiePlantCollisions(lane);
        checkZombieLawnMowerCollision(lane);
        checkLawnMowerZombieCollisions(lane);
    }

    private void checkProjectileZombieCollisions(Lane lane) {
        List<Projectile> projectilesToRemove = new ArrayList<>();

        for (Projectile projectile : lane.getProjectiles()) {
            for (Zombie zombie : lane.getZombies()) {
                if (projectile.getPosition().equals(zombie.getPosition())) {
                    String projectileType = projectile.getClass().getSimpleName();

                    
                    if (projectileType.equals("FrozenPea")) {
                        zombie.takeDamage(projectile.getDamage());
                        zombie.applySlow(); 
                    } else if (projectileType.equals("FirePea")) {
                        zombie.takeDamage(projectile.getDamage() * 2); 
                    } else {
                        zombie.takeDamage(projectile.getDamage());
                    }

                    projectilesToRemove.add(projectile);
                    break;
                }
            }
        }

        for (Projectile projectile : projectilesToRemove) {
            lane.removeProjectile(projectile);
        }
    }

    private void checkZombiePlantCollisions(Lane lane) {
        for (Zombie zombie : lane.getZombies()) {
            Plant blockingPlant = null;

            for (Plant plant : lane.getPlants()) {
                
                if (plant instanceof com.ldts.pvs.model.entities.plants.impl.PotatoMine) {
                    continue;
                }

                
                if (Math.abs(zombie.getPosition().getX() - plant.getPosition().getX()) <= 1 &&
                        zombie.getPosition().getY() == plant.getPosition().getY()) {
                    blockingPlant = plant;
                    break;
                }
            }

            if (blockingPlant != null) {
                zombie.setBlocked(true); 
                blockingPlant.takeDamage(zombie.getDamage());
            } else {
                zombie.setBlocked(false); 
            }
        }
    }

    private void checkZombieLawnMowerCollision(Lane lane) {
        LawnMower lawnMower = lane.getLawnMower();

        if (lawnMower.isUsed() || !lawnMower.isAlive()) {
            return;
        }

        
        for (Zombie zombie : lane.getZombies()) {
            if (zombie.getPosition().getX() <= 0 && zombie.isAlive()) {
                lawnMower.activate();
                break;
            }
        }
    }

    private void checkLawnMowerZombieCollisions(Lane lane) {
        LawnMower lawnMower = lane.getLawnMower();

        if (lawnMower == null || !lawnMower.isActive()) {
            return;
        }

        
        for (Zombie zombie : lane.getZombies()) {
            if (lawnMower.getPosition().equals(zombie.getPosition())) {
                zombie.die();
            }
        }
    }
}