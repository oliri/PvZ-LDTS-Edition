package com.ldts.pvs.controller;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.LawnMower;
import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.zombies.Zombie;

import java.util.Iterator;

public class CollisionController {

    public void checkCollisions(Lane lane) {
        checkProjectileZombieCollisions(lane);
        checkZombiePlantCollisions(lane);
        checkZombieLawnMowerCollision(lane);
        checkLawnMowerZombieCollisions(lane);
    }

    private void checkProjectileZombieCollisions(Lane lane) {
        Iterator<Projectile> projectileIterator = lane.getProjectiles().iterator();

        while (projectileIterator.hasNext()) {
            Projectile projectile = projectileIterator.next();

            for (Zombie zombie : lane.getZombies()) {
                // Check if projectile hit zombie (same position or very close)
                if (Math.abs(projectile.getPosition().getX() - zombie.getPosition().getX()) <= 1 &&
                        projectile.getPosition().getY() == zombie.getPosition().getY()) {

                    zombie.takeDamage(projectile.getDamage());
                    projectile.setAlive(false);
                    lane.removeProjectile(projectile);
                    break; // Projectile can only hit one zombie
                }
            }
        }
    }

    private void checkZombiePlantCollisions(Lane lane) {
        for (Zombie zombie : lane.getZombies()) {
            for (Plant plant : lane.getPlants()) {
                // Check if zombie reached plant position
                if (Math.abs(zombie.getPosition().getX() - plant.getPosition().getX()) <= 1 &&
                        zombie.getPosition().getY() == plant.getPosition().getY()) {

                    // Zombie attacks plant
                    plant.takeDamage(zombie.getDamage());
                }
            }
        }
    }

    private void checkZombieLawnMowerCollision(Lane lane) {
        LawnMower lawnMower = lane.getLawnMower();

        // Only check if lawnmower hasn't been used yet
        if (lawnMower.isUsed() || !lawnMower.isAlive()) {
            return;
        }

        // Check if any zombie reached the lawnmower position
        for (Zombie zombie : lane.getZombies()) {
            if (zombie.getPosition().getX() <= 0 && zombie.isAlive()) {
                lawnMower.activate();
                break; // Only need to activate once
            }
        }
    }

    private void checkLawnMowerZombieCollisions(Lane lane) {
        LawnMower lawnMower = lane.getLawnMower();

        // Only check collisions if lawnmower is active
        if (!lawnMower.isActive()) {
            return;
        }

        // Active lawnmower kills all zombies it passes through
        for (Zombie zombie : lane.getZombies()) {
            if (Math.abs(lawnMower.getPosition().getX() - zombie.getPosition().getX()) <= 2 &&
                    lawnMower.getPosition().getY() == zombie.getPosition().getY()) {

                zombie.die(); // Lawnmower instantly kills zombies
            }
        }
    }
}