package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.WallNut;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DefensivePlantTest {
    private WallNut plant;

    @BeforeEach
    void setUp() {
        plant = new WallNut(new Position(4, 2));
    }

    @Test
    void testHighHealth() {
        assertTrue(plant.getHealth() >= 300);
    }

    @Test
    void testSurvivesMultipleHits() {
        plant.takeDamage(100);
        plant.takeDamage(100);
        plant.takeDamage(100);
        assertFalse(plant.isDead());
    }

    @Test
    void testEventuallyDies() {
        plant.takeDamage(500);
        assertTrue(plant.isDead());
    }

    @Test
    void testGetCost() {
        assertTrue(plant.getCost() > 0);
    }
}
