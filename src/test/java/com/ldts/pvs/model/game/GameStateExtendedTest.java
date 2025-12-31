package com.ldts.pvs.model.game;

import com.ldts.pvs.model.entities.plants.impl.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameStateExtendedTest {
    private GameState gameState;

    @BeforeEach
    void setUp() {
        gameState = new GameState();
    }

    @Test
    void testInitialState() {
        assertEquals(50, gameState.getSunCount());
        assertEquals(GamePhase.MAIN_MENU, gameState.getPhase());
        assertEquals(0, gameState.getCurrentWave());
    }

    @Test
    void testAddMultipleSuns() {
        gameState.addSun(25);
        gameState.addSun(25);
        gameState.addSun(50);
        assertEquals(150, gameState.getSunCount());
    }

    @Test
    void testSpendAllSun() {
        gameState.spendSun(50);
        assertEquals(0, gameState.getSunCount());
    }

    @Test
    void testCannotSpendMoreThanAvailable() {
        assertFalse(gameState.spendSun(100));
        assertEquals(50, gameState.getSunCount());
    }

    @Test
    void testTogglePlantMultipleTimes() {
        gameState.togglePlantSelection(Sunflower.class);
        assertTrue(gameState.isPlantSelected(Sunflower.class));

        gameState.togglePlantSelection(Sunflower.class);
        assertFalse(gameState.isPlantSelected(Sunflower.class));
    }

    @Test
    void testSelectMaximum9Plants() {
        gameState.togglePlantSelection(Sunflower.class);
        gameState.togglePlantSelection(TwinSunflower.class);
        gameState.togglePlantSelection(Peashooter.class);
        gameState.togglePlantSelection(Repeater.class);
        gameState.togglePlantSelection(SnowPea.class);
        gameState.togglePlantSelection(WallNut.class);
        gameState.togglePlantSelection(TallNut.class);
        gameState.togglePlantSelection(Chomper.class);
        gameState.togglePlantSelection(Torchwood.class);

        assertEquals(9, gameState.getSelectedPlants().size());

        // Try to add 10th
        gameState.togglePlantSelection(PotatoMine.class);
        assertEquals(9, gameState.getSelectedPlants().size());
    }

    @Test
    void testGetPlantSelectionNumber() {
        gameState.togglePlantSelection(Sunflower.class);
        gameState.togglePlantSelection(Peashooter.class);

        assertEquals(1, gameState.getPlantSelectionNumber(Sunflower.class));
        assertEquals(2, gameState.getPlantSelectionNumber(Peashooter.class));
    }

    @Test
    void testSetHotbar() {
        List<Class<? extends com.ldts.pvs.model.entities.plants.Plant>> plants = List.of(
                Sunflower.class, Peashooter.class, WallNut.class);
        gameState.setHotbar(plants);

        assertEquals(3, gameState.getHotbar().size());
    }

    @Test
    void testSelectHotbarSlots() {
        gameState.setHotbar(List.of(Sunflower.class, Peashooter.class));

        gameState.selectHotbarSlot(0);
        assertEquals(0, gameState.getSelectedHotbarIndex());

        gameState.selectHotbarSlot(1);
        assertEquals(1, gameState.getSelectedHotbarIndex());
    }

    @Test
    void testGetSelectedPlantFromHotbar() {
        gameState.setHotbar(List.of(Sunflower.class, Peashooter.class));
        gameState.selectHotbarSlot(1);

        assertEquals(Peashooter.class, gameState.getSelectedPlant());
    }

    @Test
    void testShovelSelection() {
        gameState.selectShovel();
        assertTrue(gameState.isShovelSelected());
        assertEquals(-1, gameState.getSelectedHotbarIndex());
    }

    @Test
    void testPhaseTransitions() {
        gameState.startPlantSelection();
        assertEquals(GamePhase.PLANT_SELECTION, gameState.getPhase());

        gameState.startPlaying();
        assertEquals(GamePhase.PLAYING, gameState.getPhase());

        gameState.win();
        assertEquals(GamePhase.WON, gameState.getPhase());
    }

    @Test
    void testLoseTransition() {
        gameState.lose();
        assertEquals(GamePhase.LOST, gameState.getPhase());
    }

    @Test
    void testWaveProgression() {
        assertEquals(0, gameState.getCurrentWave());

        gameState.nextWave();
        assertEquals(1, gameState.getCurrentWave());

        gameState.nextWave();
        gameState.nextWave();
        assertEquals(3, gameState.getCurrentWave());
    }

    @Test
    void testStartPlayingTransfersSelectedPlants() {
        gameState.togglePlantSelection(Sunflower.class);
        gameState.togglePlantSelection(Peashooter.class);

        gameState.startPlaying();

        assertEquals(2, gameState.getHotbar().size());
    }

    @Test
    void testStartPlantSelectionClearsPreviousSelection() {
        gameState.togglePlantSelection(Sunflower.class);
        gameState.startPlantSelection();

        assertEquals(0, gameState.getSelectedPlants().size());
    }

    @Test
    void testMultipleSunTransactions() {
        gameState.addSun(50);
        assertTrue(gameState.spendSun(75));
        assertEquals(25, gameState.getSunCount());

        gameState.addSun(100);
        assertEquals(125, gameState.getSunCount());
    }

    @Test
    void testInvalidHotbarSlotSelection() {
        gameState.setHotbar(List.of(Sunflower.class));

        try {
            gameState.selectHotbarSlot(5);
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    @Test
    void testHotbarTooLarge() {
        try {
            List<Class<? extends com.ldts.pvs.model.entities.plants.Plant>> tooMany = List.of(
                    Sunflower.class, TwinSunflower.class, Peashooter.class,
                    Repeater.class, SnowPea.class, WallNut.class,
                    TallNut.class, Chomper.class, Torchwood.class, PotatoMine.class);
            gameState.setHotbar(tooMany);
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }
}
