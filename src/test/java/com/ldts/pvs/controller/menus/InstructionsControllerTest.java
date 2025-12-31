package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.InstructionsView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class InstructionsControllerTest {
    private InstructionsController controller;
    private GameState gameState;
    private InstructionsView view;

    @Mock
    private LanternaGui gui;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gameState = new GameState();
        view = new InstructionsView();
        controller = new InstructionsController(gameState, view);
    }

    @Test
    void testProcessInput() {
        controller.processInput(gui);
    }
}
