package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GamePhase;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.MainMenuView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.awt.event.MouseEvent;

public class MainMenuController {
    private final GameState gameState;
    private final MainMenuView view;

    public MainMenuController(GameState gameState, MainMenuView view) {
        this.gameState = gameState;
        this.view = view;
    }

    public void processInput(LanternaGui gui) {
        try {
            // Keyboard
            KeyStroke key = gui.getNextAction();
            if (key != null && key.getKeyType() == KeyType.ArrowUp) {
                view.selectPrevious();
            } else if (key != null && key.getKeyType() == KeyType.ArrowDown) {
                view.selectNext();
            } else if (key != null
                    && (key.getKeyType() == KeyType.Enter || key.getCharacter() != null && key.getCharacter() == ' ')) {
                activateSelected();
            }
        } catch (Exception e) {
        }

        // Mouse
        MouseEvent mouseEvent = gui.pollMouseEvent();
        if (mouseEvent != null && mouseEvent.getID() == MouseEvent.MOUSE_PRESSED) {
            int charX = mouseEvent.getX() / gui.getFontWidth();
            int charY = mouseEvent.getY() / gui.getFontHeight();

            for (int i = 0; i < 3; i++) {
                if (view.isClickingOption(charX, charY, i)) {
                    view.setSelected(i);
                    activateSelected();
                    break;
                }
            }
        }
    }

    private void activateSelected() {
        int selected = view.getSelected();
        if (selected == 0) { // Play
            gameState.setPhase(GamePhase.PLANT_SELECTION);
            gameState.startPlantSelection();
        } else if (selected == 1) { // Instructions
            gameState.setPhase(GamePhase.INSTRUCTIONS);
        } else if (selected == 2) { // Quit
            System.exit(0);
        }
    }
}
