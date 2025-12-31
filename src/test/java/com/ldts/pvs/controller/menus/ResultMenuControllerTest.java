package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.ResultMenuView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class ResultMenuControllerTest {
    private ResultMenuController controller;
    private GameState gameState;
    private ResultMenuView view;

    @Mock
    private LanternaGui gui;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gameState = new GameState();
        view = new ResultMenuView();
        controller = new ResultMenuController(gameState, view);
    }

    @Test
    void testProcessInput() {
        controller.processInput(gui);
    }

    @Test
    void testSelectNext() {
        view.selectNext();
    }
}
