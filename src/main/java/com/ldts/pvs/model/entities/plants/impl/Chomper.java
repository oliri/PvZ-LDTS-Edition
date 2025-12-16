package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.zombies.Zombie;

// Chomper - eats zombies whole, then needs time to digest
public class Chomper extends Plant {
    private static final int MAX_HEALTH = 100;
    private static final int COST = 150;
    private static final long COOLDOWN = 30000;
    private static final long DIGEST_TIME = 15000; // 15 seconds to digest zombie

    private boolean digesting = false;
    private long digestStartTime = 0;
    private Lane lane;

    public Chomper(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN);
    }

    public void setLane(Lane lane) {
        this.lane = lane;
    }

    @Override
    public void update(long deltaTime) {
        long currentTime = System.currentTimeMillis();

        // Check if finished digesting
        if (digesting && currentTime - digestStartTime >= DIGEST_TIME) {
            digesting = false;
        }

        // Only attack if not digesting
        if (!digesting && lane != null) {
            for (Zombie zombie : lane.getZombies()) {
                // Check if zombie is adjacent (x-distance <= 1)
                if (Math.abs(zombie.getPosition().getX() - position.getX()) <= 1 &&
                        zombie.getPosition().getY() == position.getY()) {
                    zombie.die(); // Eat zombie instantly
                    digesting = true;
                    digestStartTime = currentTime;
                    break; // Can only eat one zombie at a time
                }
            }
        }
    }
}
