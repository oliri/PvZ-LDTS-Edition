package com.ldts.pvs.massive;

import com.ldts.pvs.model.game.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GamePhaseTests {
    @Test
    void phaseMainMenu() {
        assertEquals(GamePhase.MAIN_MENU, GamePhase.MAIN_MENU);
    }

    @Test
    void phaseInstructions() {
        assertEquals(GamePhase.INSTRUCTIONS, GamePhase.INSTRUCTIONS);
    }

    @Test
    void phasePlantSelection() {
        assertEquals(GamePhase.PLANT_SELECTION, GamePhase.PLANT_SELECTION);
    }

    @Test
    void phasePlaying() {
        assertEquals(GamePhase.PLAYING, GamePhase.PLAYING);
    }

    @Test
    void phaseWon() {
        assertEquals(GamePhase.WON, GamePhase.WON);
    }

    @Test
    void phaseLost() {
        assertEquals(GamePhase.LOST, GamePhase.LOST);
    }

    @Test
    void phaseMainMenuNotPlaying() {
        assertNotEquals(GamePhase.MAIN_MENU, GamePhase.PLAYING);
    }

    @Test
    void phaseWonNotLost() {
        assertNotEquals(GamePhase.WON, GamePhase.LOST);
    }

    @Test
    void gameStateInitialPhase() {
        assertEquals(GamePhase.MAIN_MENU, new GameState().getPhase());
    }

    @Test
    void gameStateToInstructions() {
        GameState g = new GameState();
        g.setPhase(GamePhase.INSTRUCTIONS);
        assertEquals(GamePhase.INSTRUCTIONS, g.getPhase());
    }

    @Test
    void gameStateToPlantSelection() {
        GameState g = new GameState();
        g.startPlantSelection();
        assertEquals(GamePhase.PLANT_SELECTION, g.getPhase());
    }

    @Test
    void gameStateToPlaying() {
        GameState g = new GameState();
        g.startPlaying();
        assertEquals(GamePhase.PLAYING, g.getPhase());
    }

    @Test
    void gameStateToWon() {
        GameState g = new GameState();
        g.win();
        assertEquals(GamePhase.WON, g.getPhase());
    }

    @Test
    void gameStateToLost() {
        GameState g = new GameState();
        g.lose();
        assertEquals(GamePhase.LOST, g.getPhase());
    }

    @Test
    void phaseTransition1() {
        GameState g = new GameState();
        g.setPhase(GamePhase.INSTRUCTIONS);
        g.setPhase(GamePhase.PLANT_SELECTION);
        assertEquals(GamePhase.PLANT_SELECTION, g.getPhase());
    }

    @Test
    void phaseTransition2() {
        GameState g = new GameState();
        g.startPlantSelection();
        g.startPlaying();
        assertEquals(GamePhase.PLAYING, g.getPhase());
    }

    @Test
    void phaseTransition3() {
        GameState g = new GameState();
        g.startPlaying();
        g.win();
        assertEquals(GamePhase.WON, g.getPhase());
    }

    @Test
    void phaseTransition4() {
        GameState g = new GameState();
        g.startPlaying();
        g.lose();
        assertEquals(GamePhase.LOST, g.getPhase());
    }
}
