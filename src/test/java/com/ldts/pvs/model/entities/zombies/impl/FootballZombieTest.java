package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FootballZombieTest {
    private FootballZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new FootballZombie(new Position(11, 1));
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
    void testFastAndStrong() {
        assertTrue(zombie.getHealth() > 100);
        assertTrue(zombie.getDamage() >= 1);
    }
}
