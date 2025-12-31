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

    private static final long INITIAL_DELAY = 60000; 
    private static final long WAVE_INTERVAL = 10000; 

    private long lastWaveEndTime = 0;
    private boolean waveJustCompleted = false;

    private long gameStartTime;
    private boolean initialDelayComplete;

    public WaveController(Arena arena) {
        this.arena = arena;
        this.currentWave = 1;
        this.lastSpawnTime = 0;
        this.random = new Random();
        this.zombiesSpawnedThisWave = 0;
        this.zombiesToSpawnThisWave = 0;
        this.gameStartTime = 0;
        this.initialDelayComplete = false;
    }

    public void update(long currentTime) {
        
        if (gameStartTime == 0) {
            gameStartTime = currentTime;
            lastSpawnTime = currentTime;
        }

        
        if (!initialDelayComplete) {
            if (currentTime - gameStartTime >= INITIAL_DELAY) {
                initialDelayComplete = true;
                lastSpawnTime = currentTime; 
            } else {
                return; 
            }
        }

        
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
        this.waveJustCompleted = false; 
        this.lastWaveEndTime = 0;
    }

    public boolean isWaveComplete() {
        if (zombiesSpawnedThisWave < zombiesToSpawnThisWave) {
            return false;
        }

        
        for (Lane lane : arena.getLanes()) {
            if (!lane.getZombies().isEmpty()) {
                return false;
            }
        }

        
        if (!waveJustCompleted) {
            waveJustCompleted = true;
            lastWaveEndTime = System.currentTimeMillis();
        }

        return true;
    }

    
    public boolean canStartNextWave() {
        if (!waveJustCompleted) {
            return false;
        }

        long currentTime = System.currentTimeMillis();
        return (currentTime - lastWaveEndTime) >= WAVE_INTERVAL;
    }

    private void spawnZombie() {
        
        int laneIndex = random.nextInt(arena.getNumLanes());
        Lane lane = arena.getLane(laneIndex);

        
        Position spawnPos = new Position(arena.getWidth() - 1, laneIndex);

        
        Zombie zombie = createZombieForWave(currentWave, spawnPos);
        lane.addZombie(zombie);
    }

    private Zombie createZombieForWave(int wave, Position position) {
        int zombieType = random.nextInt(100);

        
        if (wave <= 2) {
            return new BasicZombie(position);
        }

        
        if (wave <= 5) {
            if (zombieType < 70) {
                return new BasicZombie(position);
            } else {
                return new ConeheadZombie(position);
            }
        }

        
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
        
        return 5 + (wave * 2);
    }

    private long getSpawnInterval() {
        
        return Math.max(2000, 5000 - (currentWave * 200));
    }

    public int getCurrentWave() {
        return currentWave;
    }
}