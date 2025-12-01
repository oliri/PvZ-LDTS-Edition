package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.plants.Plant;

public class Tile {
    private Position position;
    private Plant plant;

    public Tile(Position position) {
        this.position = position;
        this.plant = null;
    }

    public Position getPosition() {
        return position;
    }

    public Plant getPlant() {
        return plant;
    }

    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    public boolean isEmpty() {
        return plant == null;
    }

    public boolean hasPlant() {
        return plant != null;
    }

    public void removePlant() {
        this.plant = null;
    }
}
