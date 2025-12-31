package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class SunflowerTest {
    private Sunflower sunflower;
    private Position position;

    @Mock
    private Arena arena;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        position = new Position(3, 2);
        sunflower = new Sunflower(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(50, sunflower.getHealth());
        assertEquals(50, sunflower.getMaxHealth());
    }

    @Test
    void testInitialPosition() {
        assertEquals(position, sunflower.getPosition());
    }

    @Test
    void testTakeDamage() {
        sunflower.takeDamage(20);
        assertEquals(30, sunflower.getHealth());
        assertFalse(sunflower.isDead());
    }

    @Test
    void testTakeFatalDamage() {
        sunflower.takeDamage(60);
        assertEquals(0, sunflower.getHealth());
        assertTrue(sunflower.isDead());
    }

    @Test
    void testIsAliveInitially() {
        assertFalse(sunflower.isDead());
    }

    @Test
    void testDieMethod() {
        sunflower.die();
        assertTrue(sunflower.isDead());
        assertEquals(0, sunflower.getHealth());
    }

    @Test
    void testCost() {
        assertEquals(50, sunflower.getCost());
    }

    @Test
    void testCooldown() {
        assertEquals(7500, sunflower.getCooldown());
    }
}
