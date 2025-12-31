package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TorchwoodTest {
    private Torchwood torchwood;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(6, 3);
        torchwood = new Torchwood(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(200, torchwood.getHealth());
    }

    @Test
    void testCost() {
        assertEquals(175, torchwood.getCost());
    }

    @Test
    void testCooldown() {
        assertEquals(30000, torchwood.getCooldown());
    }

    @Test
    void testTakeDamage() {
        torchwood.takeDamage(50);
        assertEquals(150, torchwood.getHealth());
        assertFalse(torchwood.isDead());
    }
}
