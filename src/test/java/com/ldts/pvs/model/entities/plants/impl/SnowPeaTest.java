package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SnowPeaTest {
    private SnowPea snowPea;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(7, 3);
        snowPea = new SnowPea(position);
    }

    @Test
    void testCost() {
        assertEquals(175, snowPea.getCost());
    }

    @Test
    void testAttackDamage() {
        assertEquals(20, snowPea.getAttackDamage());
    }

    @Test
    void testFireRate() {
        assertEquals(1500, snowPea.getFireRate());
    }

    @Test
    void testInitialHealth() {
        assertEquals(100, snowPea.getHealth());
    }

    @Test
    void testTakeDamage() {
        snowPea.takeDamage(50);
        assertEquals(50, snowPea.getHealth());
        assertFalse(snowPea.isDead());
    }
}
