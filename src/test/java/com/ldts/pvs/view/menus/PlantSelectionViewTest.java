package com.ldts.pvs.view.menus;

import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.SpriteImageLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlantSelectionViewTest {
    private PlantSelectionView view;
    private GameState gameState;

    @BeforeEach
    void setUp() {
        view = new PlantSelectionView(null);
        gameState = new GameState();
    }

    @Test
    void testMoveSelection() {
        view.moveSelection(1, 0);
        view.moveSelection(0, 1);
        view.moveSelection(-1, 0);
        view.moveSelection(0, -1);
    }

    @Test
    void testGetSelectedPlant() {
        assertNotNull(view.getSelectedPlant());
    }

    @Test
    void testGetPlantAt() {
        var plant = view.getPlantAt(20, 8);
    }

    @Test
    void testIsClickingReady() {
        boolean result = view.isClickingReady(100, 100);
        assertFalse(result);
    }
}
