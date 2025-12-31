package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BucketZombieTest {
    private BucketZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new BucketZombie(new Position(11, 3));
    }

    @Test
    void testInitialHealth() {
        assertEquals(650, zombie.getHealth());
    }

    @Test
    void testDamage() {
        assertEquals(2, zombie.getDamage());
    }

    @Test
    void testHighDefense() {
        zombie.takeDamage(300);
        assertFalse(zombie.isDead());
    }
}
