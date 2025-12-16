package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.plants.Plant;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private final List<Lane> lanes;
    private final List<Sun> suns;

    public Arena(int width, int height, int numLanes) {
        this.width = width;
        this.height = height;
        this.lanes = new ArrayList<>();
        this.suns = new ArrayList<>();

        // Initialize lanes with lawnmowers
        for (int i = 0; i < numLanes; i++) {
            Position lawnMowerPos = new Position(0, i);
            lanes.add(new Lane(i, lawnMowerPos));
        }
    }

    public boolean canPlacePlant(Position position) {
        // Block lawnmower column (x=0)
        if (position.getX() <= 0 || position.getX() >= width)
            return false;
        if (position.getY() < 0 || position.getY() >= lanes.size())
            return false;

        Lane lane = lanes.get(position.getY());
        return lane.getPlantAt(position) == null;
    }

    public void placePlant(Plant plant, Position position) {
        if (!canPlacePlant(position)) {
            throw new IllegalArgumentException("Cannot place plant at position: " + position);
        }
        Lane lane = getLane(position.getY());
        plant.setPosition(position);

        // Set lane reference for ranged plants so they can shoot
        if (plant instanceof com.ldts.pvs.model.entities.plants.RangedPlant) {
            ((com.ldts.pvs.model.entities.plants.RangedPlant) plant).setLane(lane);
        }

        // Set lane reference for short-ranged plants (Chomper) so they can attack
        if (plant instanceof com.ldts.pvs.model.entities.plants.impl.Chomper) {
            ((com.ldts.pvs.model.entities.plants.impl.Chomper) plant).setLane(lane);
        }

        // Set lane reference for PotatoMine to trigger arm timer
        if (plant instanceof com.ldts.pvs.model.entities.plants.impl.PotatoMine) {
            ((com.ldts.pvs.model.entities.plants.impl.PotatoMine) plant).setLane(lane);
        }

        // Set lane reference for Torchwood to intercept projectiles
        if (plant instanceof com.ldts.pvs.model.entities.plants.impl.Torchwood) {
            ((com.ldts.pvs.model.entities.plants.impl.Torchwood) plant).setLane(lane);
        }

        // Set arena reference for generator plants so they can spawn suns
        if (plant instanceof com.ldts.pvs.model.entities.plants.GeneratorPlant) {
            ((com.ldts.pvs.model.entities.plants.GeneratorPlant) plant).setArena(this);
        }

        lane.addPlant(plant);
    }

    public void removePlant(Position position) {
        Lane lane = lanes.get(position.getY());
        Plant plant = lane.getPlantAt(position);
        if (plant != null) {
            lane.removePlant(plant);
        }
    }

    public void addSun(Sun sun) {
        suns.add(sun);
    }

    public void removeSun(Sun sun) {
        suns.remove(sun);
    }

    public List<Lane> getLanes() {
        return lanes;
    }

    public Lane getLane(int index) {
        return lanes.get(index);
    }

    public List<Sun> getSuns() {
        return suns;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getNumLanes() {
        return lanes.size();
    }
}