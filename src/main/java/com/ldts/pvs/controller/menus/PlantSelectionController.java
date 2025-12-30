package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.game.GamePhase;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.PlantSelectionView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class PlantSelectionController {
    private final GameState gameState;
    private final PlantSelectionView view;

    public PlantSelectionController(GameState gameState, PlantSelectionView view) {
        this.gameState = gameState;
        this.view = view;
    }

    public void processInput(LanternaGui gui) {
        try {
            // Keyboard
            KeyStroke key = gui.getNextAction();
            if (key != null) {
                if (key.getKeyType() == KeyType.ArrowUp)
                    view.moveSelection(-1, 0);
                else if (key.getKeyType() == KeyType.ArrowDown)
                    view.moveSelection(1, 0);
                else if (key.getKeyType() == KeyType.ArrowLeft)
                    view.moveSelection(0, -1);
                else if (key.getKeyType() == KeyType.ArrowRight)
                    view.moveSelection(0, 1);
                else if (key.getKeyType() == KeyType.Enter
                        || (key.getCharacter() != null && key.getCharacter() == ' ')) {
                    Class<? extends Plant> plant = view.getSelectedPlant();
                    if (plant != null) {
                        gameState.togglePlantSelection(plant);
                    }
                }
                // R key to activate Ready
                else if (key.getCharacter() != null && (key.getCharacter() == 'r' || key.getCharacter() == 'R')) {
                    if (gameState.getSelectedPlants().size() > 0) {
                        gameState.startPlaying();
                    }
                }
            }
        } catch (Exception e) {
        }

        // Mouse - only for plant selection
        java.awt.event.MouseEvent mouseEvent = gui.pollMouseEvent();
        if (mouseEvent != null && mouseEvent.getID() == java.awt.event.MouseEvent.MOUSE_PRESSED) {
            int charX = mouseEvent.getX() / gui.getFontWidth();
            int charY = mouseEvent.getY() / gui.getFontHeight();

            // Check plant click only
            Class<? extends Plant> plant = view.getPlantAt(charX, charY);
            if (plant != null) {
                gameState.togglePlantSelection(plant);
            }
        }
    }
}
