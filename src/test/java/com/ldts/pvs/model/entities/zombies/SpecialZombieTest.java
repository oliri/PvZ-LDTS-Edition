package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.impl.DancingZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecialZombieTest {
    private DancingZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new DancingZombie(new Position(11, 2));
    }

    @Test
    void testCanSummonBackup() {
        assertTrue(zombie.canSummonBackup());
    }

    @Test
    void testSummonBackup() {
        zombie.summonBackup();
        assertFalse(zombie.canSummonBackup());
    }

    @Test
    void testGetHealth() {
        assertTrue(zombie.getHealth() > 0);
    }

    @Test
    void testGetDamage() {
        assertTrue(zombie.getDamage() > 0);
    }
}
