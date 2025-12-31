package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class PotatoMineTest {
    private PotatoMine potatoMine;
    private Position position;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        position = new Position(7, 1);
        potatoMine = new PotatoMine(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(1, potatoMine.getHealth()); // Only 1 HP
    }

    @Test
    void testCost() {
        assertEquals(25, potatoMine.getCost()); // Cheapest plant
    }

    @Test
    void testCooldown() {
        assertEquals(30000, potatoMine.getCooldown());
    }

    @Test
    void testInitiallyNotArmed() {
        assertFalse(potatoMine.isArmed());
    }

    @Test
    void testSetLane() {
        potatoMine.setLane(lane);
        assertFalse(potatoMine.isArmed()); // Still not armed right after planting
    }

    @Test
    void testOneShot() {
        // Takes any damage and dies (1 HP)
        potatoMine.takeDamage(1);
        assertTrue(potatoMine.isDead());
    }
}
