package com.ldts.pvs.controller;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.*;
import com.ldts.pvs.model.entities.zombies.impl.*;

import java.util.Random;

public class WaveController {
    private final Arena arena;
    private int currentWave;
    private long lastSpawnTime;
    private final Random random;
    private int zombiesSpawnedThisWave;
    private int zombiesToSpawnThisWave;

    public WaveController(Arena arena) {
        this.arena = arena;
        this.currentWave = 0;
        this.lastSpawnTime = 0;
        this.random = new Random();
        this.zombiesSpawnedThisWave = 0;
        this.zombiesToSpawnThisWave = 0;
    }

    public void update(long currentTime) {
        // Check if it's time to spawn a zombie
        long timeSinceLastSpawn = currentTime - lastSpawnTime;
        long spawnInterval = getSpawnInterval();

        if (timeSinceLastSpawn >= spawnInterval && zombiesSpawnedThisWave < zombiesToSpawnThisWave) {
            spawnZombie();
            lastSpawnTime = currentTime;
            zombiesSpawnedThisWave++;
        }
    }

    public void startWave(int waveNumber) {
        this.currentWave = waveNumber;
        this.zombiesSpawnedThisWave = 0;
        this.zombiesToSpawnThisWave = calculateZombiesForWave(waveNumber);
        this.lastSpawnTime = System.currentTimeMillis();
    }

    public boolean isWaveComplete() {
        if (zombiesSpawnedThisWave < zombiesToSpawnThisWave) {
            return false;
        }

        // Check if all zombies are dead
        for (Lane lane : arena.getLanes()) {
            if (!lane.getZombies().isEmpty()) {
                return false;
            }
        }

        return true;
    }

    private void spawnZombie() {
        // Pick random lane
        int laneIndex = random.nextInt(arena.getNumLanes());
        Lane lane = arena.getLane(laneIndex);

        // Spawn position at the right edge
        Position spawnPos = new Position(arena.getWidth() - 1, laneIndex);

        // Create zombie based on wave difficulty
        Zombie zombie = createZombieForWave(currentWave, spawnPos);
        lane.addZombie(zombie);
    }

    private Zombie createZombieForWave(int wave, Position position) {
        int zombieType = random.nextInt(100);

        // Wave 1-2: Only basic zombies
        if (wave <= 2) {
            return new BasicZombie(position);
        }

        // Wave 3-5: Add coneheads
        if (wave <= 5) {
            if (zombieType < 70) {
                return new BasicZombie(position);
            } else {
                return new ConeheadZombie(position);
            }
        }

        // Wave 6-10: Add more variety
        if (wave <= 10) {
            if (zombieType < 50) {
                return new BasicZombie(position);
            } else if (zombieType < 75) {
                return new ConeheadZombie(position);
            } else if (zombieType < 90) {
                return new BucketZombie(position);
            } else {
                return new FootballZombie(position);
            }
        }

        // Wave 11+: All types
        if (zombieType < 40) {
            return new BasicZombie(position);
        } else if (zombieType < 60) {
            return new ConeheadZombie(position);
        } else if (zombieType < 75) {
            return new BucketZombie(position);
        } else if (zombieType < 85) {
            return new FootballZombie(position);
        } else if (zombieType < 95) {
            return new NewspaperZombie(position);
        } else {
            return new Gargantuar(position);
        }
    }

    private int calculateZombiesForWave(int wave) {
        // More zombies each wave
        return 5 + (wave * 2);
    }

    private long getSpawnInterval() {
        // Faster spawning in later waves
        return Math.max(2000, 5000 - (currentWave * 200));
    }

    public int getCurrentWave() {
        return currentWave;
    }
}