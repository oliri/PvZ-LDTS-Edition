package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.zombies.Zombie;

import java.util.ArrayList;
import java.util.List;

public class Lane {
    private final int laneIndex;
    private final List<Plant> plants;
    private final List<Zombie> zombies;
    private final List<Projectile> projectiles;
    private final LawnMower lawnMower;

    public Lane(int laneIndex, Position lawnMowerPosition) {
        this.laneIndex = laneIndex;
        this.plants = new ArrayList<>();
        this.zombies = new ArrayList<>();
        this.projectiles = new ArrayList<>();
        this.lawnMower = new LawnMower(lawnMowerPosition);
    }

    public void addPlant(Plant plant) {
        plants.add(plant);
    }

    public void removePlant(Plant plant) {
        plants.remove(plant);
    }

    public void addZombie(Zombie zombie) {
        zombies.add(zombie);
    }

    public void removeZombie(Zombie zombie) {
        zombies.remove(zombie);
    }

    public void addProjectile(Projectile projectile) {
        projectiles.add(projectile);
    }

    public void removeProjectile(Projectile projectile) {
        projectiles.remove(projectile);
    }

    public List<Plant> getPlants() {
        return plants;
    }

    public List<Zombie> getZombies() {
        return zombies;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public LawnMower getLawnMower() {
        return lawnMower;
    }

    public int getLaneIndex() {
        return laneIndex;
    }

    public Plant getPlantAt(Position position) {
        return plants.stream()
                .filter(p -> p.getPosition().equals(position))
                .findFirst()
                .orElse(null);
    }
}
