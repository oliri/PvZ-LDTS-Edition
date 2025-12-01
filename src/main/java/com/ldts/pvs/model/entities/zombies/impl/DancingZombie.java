package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.SpecialZombie;

public class DancingZombie extends SpecialZombie {
    private static final int MAX_HEALTH = 250;
    private static final int DAMAGE = 10;
    private static final int SPEED = 1;
    private boolean hasBackupDancers = true;

    public DancingZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED);
    }

    public boolean canSummonBackup() {
        return hasBackupDancers;
    }

    public void summonBackup() {
        // TODO: Logic to spawn backup dancer zombies
        hasBackupDancers = false;
    }
}
