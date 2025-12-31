package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.MainMenuView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class MainMenuControllerTest {
    private MainMenuController controller;
    private GameState gameState;
    private MainMenuView view;

    @Mock
    private LanternaGui gui;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gameState = new GameState();
        view = new MainMenuView();
        controller = new MainMenuController(gameState, view);
    }

    @Test
    void testProcessInput() {
        controller.processInput(gui);
    }

    @Test
    void testNavigateUp() {
        view.selectPrevious();
        assertTrue(view.getSelected() >= 0);
    }

    @Test
    void testNavigateDown() {
        view.selectNext();
        assertTrue(view.getSelected() <= 2);
    }
}
