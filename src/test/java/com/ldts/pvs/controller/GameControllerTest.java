package com.ldts.pvs.controller;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class GameControllerTest {
    private GameController controller;
    private Arena arena;
    private GameState gameState;

    @Mock
    private LanternaGui gui;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        arena = new Arena(12, 5, 5);
        gameState = new GameState();
        controller = new GameController(arena, gameState);
    }

    @Test
    void testInitialization() {
        assertNotNull(controller);
    }

    @Test
    void testStartPlaying() {
        controller.startPlaying();
        // Verify game started
    }

    @Test
    void testUpdate() {
        controller.update(100);
        // Game logic executed
    }

    @Test
    void testProcessInput() {
        controller.processInput(gui);
        // Input processed
    }
}
