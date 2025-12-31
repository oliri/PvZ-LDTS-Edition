package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DancingZombieTest {
    private DancingZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new DancingZombie(new Position(11, 2));
    }

    @Test
    void testInitialHealth() {
        assertTrue(zombie.getHealth() > 0);
    }

    @Test
    void testDamage() {
        assertTrue(zombie.getDamage() > 0);
    }

    @Test
    void testTakeDamage() {
        int initialHealth = zombie.getHealth();
        zombie.takeDamage(50);
        assertEquals(initialHealth - 50, zombie.getHealth());
    }
}
