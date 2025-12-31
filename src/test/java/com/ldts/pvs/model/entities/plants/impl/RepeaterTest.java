package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class RepeaterTest {
    private Repeater repeater;
    private Position position;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        position = new Position(6, 2);
        repeater = new Repeater(position);
    }

    @Test
    void testCost() {
        assertEquals(200, repeater.getCost());
    }

    @Test
    void testAttackDamage() {
        assertEquals(20, repeater.getAttackDamage());
    }

    @Test
    void testFireRate() {
        assertEquals(1500, repeater.getFireRate());
    }

    @Test
    void testInitialHealth() {
        assertEquals(100, repeater.getHealth());
    }

    @Test
    void testTakeDamage() {
        repeater.takeDamage(40);
        assertEquals(60, repeater.getHealth());
        assertFalse(repeater.isDead());
    }
}
