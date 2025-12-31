package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.entities.plants.impl.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlantCostsTest {

    @Test
    void testSunflowerCost() {
        assertEquals(50, PlantCosts.getCost(Sunflower.class));
    }

    @Test
    void testTwinSunflowerCost() {
        assertEquals(150, PlantCosts.getCost(TwinSunflower.class));
    }

    @Test
    void testPeashooterCost() {
        assertEquals(100, PlantCosts.getCost(Peashooter.class));
    }

    @Test
    void testRepeaterCost() {
        assertEquals(200, PlantCosts.getCost(Repeater.class));
    }

    @Test
    void testSnowPeaCost() {
        assertEquals(175, PlantCosts.getCost(SnowPea.class));
    }

    @Test
    void testWallNutCost() {
        assertEquals(50, PlantCosts.getCost(WallNut.class));
    }

    @Test
    void testTallNutCost() {
        assertEquals(125, PlantCosts.getCost(TallNut.class));
    }

    @Test
    void testChomperCost() {
        assertEquals(150, PlantCosts.getCost(Chomper.class));
    }

    @Test
    void testTorchwoodCost() {
        assertEquals(175, PlantCosts.getCost(Torchwood.class));
    }

    @Test
    void testPotatoMineCost() {
        assertEquals(25, PlantCosts.getCost(PotatoMine.class));
    }

    @Test
    void testUnknownPlantCost() {
        // Should return 0 for unknown plant types
        assertEquals(0, PlantCosts.getCost(Plant.class));
    }
}
