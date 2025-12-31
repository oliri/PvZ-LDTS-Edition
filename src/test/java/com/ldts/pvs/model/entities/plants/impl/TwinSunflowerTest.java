package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwinSunflowerTest {
    private TwinSunflower twinSunflower;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(2, 1);
        twinSunflower = new TwinSunflower(position);
    }

    @Test
    void testCost() {
        assertEquals(150, twinSunflower.getCost());
    }

    @Test
    void testInitialHealth() {
        assertEquals(50, twinSunflower.getHealth());
    }

    @Test
    void testCooldown() {
        assertEquals(7500, twinSunflower.getCooldown());
    }

    @Test
    void testTakeDamage() {
        twinSunflower.takeDamage(20);
        assertEquals(30, twinSunflower.getHealth());
        assertFalse(twinSunflower.isDead());
    }
}
