package com.aor.pvs.model.arena;

import com.aor.pvs.controller.CollisionController;
import com.aor.pvs.model.entities.plants.Plant;
import com.aor.pvs.model.entities.projectiles.Projectile;
import com.aor.pvs.model.entities.zombies.Zombie;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private static final int default_lanes = 5;
    private static final int default_columns = 9;

    private int width; // Number of columns
    private int height; // Number of lanes
    private List<Lane> lanes;
    private CollisionController collisionController;

    public Arena() {
        this(default_columns, default_lanes);
    }

    public Arena(int width, int height) {
        this(width, height, new CollisionController());
    }

    public Arena(int width, int height, CollisionController collisionController) {
        this.width = width;
        this.height = height;
        this.lanes = new ArrayList<>();
        this.collisionController = collisionController;

        initializeLanes();
    }

    private void initializeLanes() {
        for (int i = 0; i < height; i++) {
            lanes.add(new Lane(i));
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Lane getLane(int index) {
        if (index >= 0 && index < lanes.size()) {
            return lanes.get(index);
        }
        return null;
    }

    public List<Lane> getLanes() {
        return new ArrayList<>(lanes);
    }

    public boolean canPlacePlant(Position position, int laneIndex) {
        // Check if position is within bounds
        if (position.getX() < 0 || position.getX() >= width ||
                laneIndex < 0 || laneIndex >= height) {
            return false;
        }

        // Check if lane doesn't have a plant at that position
        Lane lane = getLane(laneIndex);
        if (lane != null) {
            return !lane.hasPlantAt(position);
        }

        return false;
    }

    public void placePlant(Plant plant, int laneIndex) {
        Lane lane = getLane(laneIndex);
        if (lane != null) {
            lane.addPlant(plant);
        }
    }

    public void spawnZombie(Zombie zombie, int laneIndex) {
        Lane lane = getLane(laneIndex);
        if (lane != null) {
            lane.addZombie(zombie);
        }
    }

    public void spawnProjectile(Projectile projectile, int laneIndex) {
        Lane lane = getLane(laneIndex);
        if (lane != null) {
            lane.addProjectile(projectile);
        }
    }

    public void update(long deltaTime) {
        // Update entities in all lanes
        for (Lane lane : lanes) {
            lane.updateEntities(deltaTime);
        }

        // Check collisions using CollisionController
        for (Lane lane : lanes) {
            collisionController.checkCollisions(lane);
        }

        // Remove dead entities
        for (Lane lane : lanes) {
            lane.removeDeadEntities();
        }
    }

    public boolean hasZombieReachedEnd() {
        for (Lane lane : lanes) {
            for (Zombie zombie : lane.getZombies()) {
                if (zombie.getPosition().getX() <= 0 && zombie.isAlive()) {
                    // Check if lawnmower is still available
                    if (lane.getLawnMower().isUsed()) {
                        return true; // No lawnmower to save us!
                    }
                }
            }
        }
        return false;
    }
}