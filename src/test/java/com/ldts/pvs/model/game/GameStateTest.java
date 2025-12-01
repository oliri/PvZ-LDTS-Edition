package com.ldts.pvs.model.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
        assertEquals(GameState.GamePhase.PLANT_SELECTION, gameState.getPhase());
    }

    @Test
    void testStartPlaying() {
        gameState.startPlaying();
        assertEquals(GameState.GamePhase.PLAYING, gameState.getPhase());
    }

    @Test
    void testWin() {
        gameState.win();
        assertEquals(GameState.GamePhase.WON, gameState.getPhase());
    }

    @Test
    void testLose() {
        gameState.lose();
        assertEquals(GameState.GamePhase.LOST, gameState.getPhase());
    }
}
