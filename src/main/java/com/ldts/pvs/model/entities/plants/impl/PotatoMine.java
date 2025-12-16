package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.DefensivePlant;
import com.ldts.pvs.model.entities.zombies.Zombie;

public class PotatoMine extends DefensivePlant {
    private static final int MAX_HEALTH = 1; // Dies on explosion
    private static final int COST = 25;
    private static final long COOLDOWN = 30000; // 30 seconds
    private static final long ARM_TIME = 7000; // 7 seconds to arm

    private boolean armed = false;
    private long plantedTime = 0;
    private Lane lane;

    public PotatoMine(Position position) {
        super(position, MAX_HEALTH, COST, COOLDOWN);
    }

    public void setLane(Lane lane) {
        this.lane = lane;
        this.plantedTime = System.currentTimeMillis(); // Start arm timer
    }

    @Override
    public void update(long deltaTime) {
        long currentTime = System.currentTimeMillis();

        // Check if mine is armed
        if (!armed) {
            if (currentTime - plantedTime >= ARM_TIME) {
                armed = true; // Now ready to explode
            }
            return; // Not armed yet, do nothing
        }

        // If armed, check for zombie on same position
        if (lane != null) {
            for (Zombie zombie : lane.getZombies()) {
                if (zombie.getPosition().equals(position) && zombie.isAlive()) {
                    // EXPLODE!
                    zombie.die(); // Kill zombie
                    this.die(); // Kill self (mine explodes only once)
                    break;
                }
            }
        }
    }

    public boolean isArmed() {
        return armed;
    }
}
