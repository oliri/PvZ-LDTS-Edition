package com.ldts.pvs.model.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {
    private GameState gameState;

    @BeforeEach
    void setUp() {
        gameState = new GameState();
    }

    @Test
    void testInitialSunCount() {
        assertEquals(50, gameState.getSunCount());
    }

    @Test
    void testAddSun() {
        gameState.addSun(25);
        assertEquals(75, gameState.getSunCount());
    }

    @Test
    void testSpendSunSuccess() {
        assertTrue(gameState.spendSun(30));
        assertEquals(20, gameState.getSunCount());
    }

    @Test
    void testSpendSunFailure() {
        assertFalse(gameState.spendSun(100));
        assertEquals(50, gameState.getSunCount());
    }

    @Test
    void testInitialPhase() {
        assertEquals(GamePhase.MAIN_MENU, gameState.getPhase());
    }

    @Test
    void testStartPlaying() {
        gameState.startPlaying();
        assertEquals(GamePhase.PLAYING, gameState.getPhase());
    }

    @Test
    void testWin() {
        gameState.win();
        assertEquals(GamePhase.WON, gameState.getPhase());
    }

    @Test
    void testLose() {
        gameState.lose();
        assertEquals(GamePhase.LOST, gameState.getPhase());
    }

    @Test
    void testSelectPlant() {
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Sunflower.class);
        assertEquals(1, gameState.getSelectedPlants().size());
    }

    @Test
    void testDeselectPlant() {
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Peashooter.class);
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Peashooter.class);
        assertEquals(0, gameState.getSelectedPlants().size());
    }

    @Test
    void testCannotSelectMoreThan9Plants() {
        for (int i = 0; i < 10; i++) {
            gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Sunflower.class);
        }
        assertTrue(gameState.getSelectedPlants().size() <= 9);
    }

    @Test
    void testSetPhase() {
        gameState.setPhase(GamePhase.INSTRUCTIONS);
        assertEquals(GamePhase.INSTRUCTIONS, gameState.getPhase());
    }

    @Test
    void testStartPlantSelection() {
        gameState.startPlantSelection();
        assertEquals(GamePhase.PLANT_SELECTION, gameState.getPhase());
    }

    @Test
    void testSelectHotbarSlot() {
        gameState.setHotbar(List.of(com.ldts.pvs.model.entities.plants.impl.Sunflower.class));
        gameState.selectHotbarSlot(0);
        assertEquals(0, gameState.getSelectedHotbarIndex());
    }

    @Test
    void testSelectShovel() {
        gameState.selectShovel();
        assertTrue(gameState.isShovelSelected());
    }

    @Test
    void testNextWave() {
        gameState.nextWave();
        assertEquals(1, gameState.getCurrentWave());
    }
}
