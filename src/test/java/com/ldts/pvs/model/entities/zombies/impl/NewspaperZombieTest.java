package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NewspaperZombieTest {
    private NewspaperZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new NewspaperZombie(new Position(10, 4));
    }

    @Test
    void testInitialHealth() {
        assertTrue(zombie.getHealth() > 0);
    }

    @Test
    void testDamage() {
        assertEquals(2, zombie.getDamage());
    }
}
