package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.model.game.GamePhase;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.PlantSelectionView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class PlantSelectionControllerTest {
    private PlantSelectionController controller;
    private GameState gameState;
    private PlantSelectionView view;

    @Mock
    private LanternaGui gui;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gameState = new GameState();
        view = new PlantSelectionView(null);
        controller = new PlantSelectionController(gameState, view);
    }

    @Test
    void testProcessInput() {
        controller.processInput(gui);
    }

    @Test
    void testMoveUp() {
        view.moveSelection(-1, 0);
    }

    @Test
    void testMoveDown() {
        view.moveSelection(1, 0);
    }

    @Test
    void testMoveLeft() {
        view.moveSelection(0, -1);
    }

    @Test
    void testMoveRight() {
        view.moveSelection(0, 1);
    }

    @Test
    void testTogglePlant() {
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Sunflower.class);
        assertTrue(gameState.isPlantSelected(com.ldts.pvs.model.entities.plants.impl.Sunflower.class));
    }

    @Test
    void testDeselectPlant() {
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Peashooter.class);
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Peashooter.class);
        assertFalse(gameState.isPlantSelected(com.ldts.pvs.model.entities.plants.impl.Peashooter.class));
    }

    @Test
    void testCannotStartWithoutPlants() {
        assertEquals(0, gameState.getSelectedPlants().size());
    }

    @Test
    void testCanStartWithPlants() {
        gameState.togglePlantSelection(com.ldts.pvs.model.entities.plants.impl.Sunflower.class);
        assertTrue(gameState.getSelectedPlants().size() > 0);
    }
}
