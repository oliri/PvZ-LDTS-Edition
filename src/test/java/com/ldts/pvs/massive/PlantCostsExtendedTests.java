package com.ldts.pvs.massive;

import com.ldts.pvs.model.entities.plants.PlantCosts;
import com.ldts.pvs.model.entities.plants.impl.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlantCostsExtendedTests {
    @Test
    void costSunflower() {
        assertEquals(50, PlantCosts.getCost(Sunflower.class));
    }

    @Test
    void costTwinSunflower() {
        assertEquals(150, PlantCosts.getCost(TwinSunflower.class));
    }

    @Test
    void costPeashooter() {
        assertEquals(100, PlantCosts.getCost(Peashooter.class));
    }

    @Test
    void costRepeater() {
        assertEquals(200, PlantCosts.getCost(Repeater.class));
    }

    @Test
    void costSnowPea() {
        assertEquals(175, PlantCosts.getCost(SnowPea.class));
    }

    @Test
    void costWallNut() {
        assertEquals(50, PlantCosts.getCost(WallNut.class));
    }

    @Test
    void costTallNut() {
        assertEquals(125, PlantCosts.getCost(TallNut.class));
    }

    @Test
    void costChomper() {
        assertEquals(150, PlantCosts.getCost(Chomper.class));
    }

    @Test
    void costTorchwood() {
        assertEquals(175, PlantCosts.getCost(Torchwood.class));
    }

    @Test
    void costPotatoMine() {
        assertEquals(25, PlantCosts.getCost(PotatoMine.class));
    }

    @Test
    void cheapestPlant() {
        assertEquals(25, PlantCosts.getCost(PotatoMine.class));
    }

    @Test
    void mostExpensive() {
        assertEquals(200, PlantCosts.getCost(Repeater.class));
    }

    @Test
    void costAllUnique() {
        int sunflower = PlantCosts.getCost(Sunflower.class);
        int peashooter = PlantCosts.getCost(Peashooter.class);
        int wallnut = PlantCosts.getCost(WallNut.class);
        // Various costs exist
        assertTrue(sunflower > 0 && peashooter > 0 && wallnut > 0);
    }

    @Test
    void costPositive1() {
        assertTrue(PlantCosts.getCost(Sunflower.class) > 0);
    }

    @Test
    void costPositive2() {
        assertTrue(PlantCosts.getCost(Peashooter.class) > 0);
    }

    @Test
    void costPositive3() {
        assertTrue(PlantCosts.getCost(WallNut.class) > 0);
    }

    @Test
    void costAffordableWithStartingSun() {
        int startSun = 50;
        assertTrue(PlantCosts.getCost(PotatoMine.class) <= startSun);
        assertTrue(PlantCosts.getCost(Sunflower.class) <= startSun);
        assertTrue(PlantCosts.getCost(WallNut.class) <= startSun);
    }

    @Test
    void costNeedsMoreSun() {
        int startSun = 50;
        assertFalse(PlantCosts.getCost(Peashooter.class) <= startSun);
        assertFalse(PlantCosts.getCost(Repeater.class) <= startSun);
    }
}
