package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Sunflower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlantTest {
    private Sunflower plant;

    @BeforeEach
    void setUp() {
        plant = new Sunflower(new Position(3, 2));
    }

    @Test
    void testGetCost() {
        assertEquals(50, plant.getCost());
    }

    @Test
    void testGetCooldown() {
        assertEquals(7500, plant.getCooldown());
    }

    @Test
    void testGetMaxHealth() {
        assertEquals(50, plant.getMaxHealth());
    }

    @Test
    void testGetHealth() {
        assertEquals(50, plant.getHealth());
    }

    @Test
    void testIsDead() {
        assertFalse(plant.isDead());
    }

    @Test
    void testTakeDamageBecomesDead() {
        plant.takeDamage(60);
        assertTrue(plant.isDead());
    }

    @Test
    void testDie() {
        plant.die();
        assertTrue(plant.isDead());
        assertEquals(0, plant.getHealth());
    }
}
