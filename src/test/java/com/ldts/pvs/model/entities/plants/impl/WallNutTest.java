package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WallNutTest {
    private WallNut wallNut;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(4, 3);
        wallNut = new WallNut(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(400, wallNut.getHealth());
        assertEquals(400, wallNut.getMaxHealth());
    }

    @Test
    void testInitialPosition() {
        assertEquals(position, wallNut.getPosition());
    }

    @Test
    void testHighDefense() {
        // WallNut should have very high HP
        assertTrue(wallNut.getHealth() >= 400);
    }

    @Test
    void testCost() {
        assertEquals(50, wallNut.getCost());
    }

    @Test
    void testCooldown() {
        assertEquals(30000, wallNut.getCooldown()); // 30 seconds
    }

    @Test
    void testTakeDamageSurvivesMultipleHits() {
        wallNut.takeDamage(50);
        assertEquals(350, wallNut.getHealth());
        assertFalse(wallNut.isDead());

        wallNut.takeDamage(50);
        assertEquals(300, wallNut.getHealth());
        assertFalse(wallNut.isDead());

        wallNut.takeDamage(50);
        assertEquals(250, wallNut.getHealth());
        assertFalse(wallNut.isDead());
    }

    @Test
    void testTakeFatalDamage() {
        wallNut.takeDamage(500);
        assertEquals(0, wallNut.getHealth());
        assertTrue(wallNut.isDead());
    }

    @Test
    void testIsAliveInitially() {
        assertFalse(wallNut.isDead());
    }

    @Test
    void testDieMethod() {
        wallNut.die();
        assertTrue(wallNut.isDead());
        assertEquals(0, wallNut.getHealth());
    }

    @Test
    void testHealthNeverNegative() {
        wallNut.takeDamage(1000);
        assertEquals(0, wallNut.getHealth());
        assertTrue(wallNut.isDead());
    }

    @Test
    void testDefenseAgainstStrongAttack() {
        // Even strong zombie (100 damage) needs multiple hits
        wallNut.takeDamage(100);
        assertFalse(wallNut.isDead());
        wallNut.takeDamage(100);
        assertFalse(wallNut.isDead());
        wallNut.takeDamage(100);
        assertFalse(wallNut.isDead());
        wallNut.takeDamage(100);
        assertTrue(wallNut.isDead());
    }
}
