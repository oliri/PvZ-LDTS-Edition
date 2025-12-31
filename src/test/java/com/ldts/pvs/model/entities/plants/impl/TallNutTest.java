package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TallNutTest {
    private TallNut tallNut;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(5, 2);
        tallNut = new TallNut(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(800, tallNut.getHealth());
        assertEquals(800, tallNut.getMaxHealth());
    }

    @Test
    void testCost() {
        assertEquals(125, tallNut.getCost());
    }

    @Test
    void testCooldown() {
        assertEquals(30000, tallNut.getCooldown());
    }

    @Test
    void testExtremelyHighDefense() {
        assertTrue(tallNut.getHealth() >= 800);
    }

    @Test
    void testSurvivesMassiveAttack() {
        tallNut.takeDamage(200);
        assertFalse(tallNut.isDead());
        assertEquals(600, tallNut.getHealth());
    }

    @Test
    void testTakeFatalDamage() {
        tallNut.takeDamage(900);
        assertTrue(tallNut.isDead());
    }
}
