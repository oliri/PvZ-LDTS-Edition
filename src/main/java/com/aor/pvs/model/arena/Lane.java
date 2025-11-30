package com.aor.pvs.model.arena;

import com.aor.pvs.model.entities.plants.Plant;
import com.aor.pvs.model.entities.projectiles.Projectile;
import com.aor.pvs.model.entities.zombies.Zombie;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Lane {
    private static final int GRID_SIZE = 9; // 9 columns

    private int laneNumber;
    private Tile[] tiles; // Grid-based plant storage
    private LawnMower lawnMower;
    private List<Zombie> zombies;
    private List<Projectile> projectiles;

    public Lane(int laneNumber) {
        this.laneNumber = laneNumber;
        this.tiles = new Tile[GRID_SIZE];
        this.zombies = new ArrayList<>();
        this.projectiles = new ArrayList<>();
        this.lawnMower = new LawnMower(new Position(0, laneNumber));

        initializeTiles();
    }

    private void initializeTiles() {
        for (int i = 0; i < GRID_SIZE; i++) {
            tiles[i] = new Tile(new Position(i, laneNumber));
        }
    }

    public int getLaneNumber() {
        return laneNumber;
    }

    public Tile[] getTiles() {
        return tiles;
    }

    public Tile getTile(int column) {
        if (column >= 0 && column < GRID_SIZE) {
            return tiles[column];
        }
        return null;
    }

    public LawnMower getLawnMower() {
        return lawnMower;
    }

    public List<Plant> getPlants() {
        List<Plant> plants = new ArrayList<>();
        for (Tile tile : tiles) {
            if (tile.hasPlant()) {
                plants.add(tile.getPlant());
            }
        }
        return plants;
    }

    public List<Zombie> getZombies() {
        return new ArrayList<>(zombies);
    }

    public List<Projectile> getProjectiles() {
        return new ArrayList<>(projectiles);
    }

    public boolean hasPlantAt(Position position) {
        int column = position.getX();
        if (column >= 0 && column < GRID_SIZE) {
            return tiles[column].hasPlant();
        }
        return false;
    }

    public void addPlant(Plant plant) {
        int column = plant.getPosition().getX();
        if (column >= 0 && column < GRID_SIZE) {
            Tile tile = tiles[column];
            if (tile.isEmpty()) {
                tile.setPlant(plant);
            }
        }
    }

    public void removePlant(Plant plant) {
        for (Tile tile : tiles) {
            if (tile.getPlant() == plant) {
                tile.removePlant();
                return;
            }
        }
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

    public boolean hasZombiesAtPosition(int x) {
        for (Zombie zombie : zombies) {
            if (zombie.getPosition().getX() <= x + 1 && zombie.getPosition().getX() >= x - 1) {
                return true;
            }
        }
        return false;
    }

    public void updateEntities(long deltaTime) {
        // Update plants (from tiles)
        for (Tile tile : tiles) {
            if (tile.hasPlant()) {
                tile.getPlant().update(deltaTime);
            }
        }

        // Update zombies
        for (Zombie zombie : zombies) {
            zombie.update(deltaTime);
        }

        // Update projectiles
        for (Projectile projectile : projectiles) {
            projectile.update(deltaTime);
        }

        // Update lawnmower if active
        if (lawnMower.isActive()) {
            lawnMower.update(deltaTime);
        }
    }

    public void removeDeadEntities() {
        // Remove dead plants from tiles
        for (Tile tile : tiles) {
            if (tile.hasPlant() && tile.getPlant().isDead()) {
                tile.removePlant();
            }
        }

        // Remove dead zombies
        Iterator<Zombie> zombieIterator = zombies.iterator();
        while (zombieIterator.hasNext()) {
            Zombie z = zombieIterator.next();
            if (z.isDead()) {
                zombieIterator.remove();
            }
        }

        // Remove "dead" projectiles
        Iterator<Projectile> projectileIterator = projectiles.iterator();
        while (projectileIterator.hasNext()) {
            Projectile p = projectileIterator.next();
            if (!p.isAlive()) {
                projectileIterator.remove();
            }
        }
    }
}
