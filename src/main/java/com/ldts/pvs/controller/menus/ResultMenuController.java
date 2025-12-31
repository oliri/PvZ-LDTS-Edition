package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GamePhase;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.ResultMenuView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.awt.event.MouseEvent;

public class ResultMenuController {
    private final GameState gameState;
    private final ResultMenuView view;

    public ResultMenuController(GameState gameState, ResultMenuView view) {
        this.gameState = gameState;
        this.view = view;
    }

    public void processInput(LanternaGui gui) {
        try {
            // Keyboard
            KeyStroke key = gui.getNextAction();
            if (key != null) {
                if (key.getKeyType() == KeyType.ArrowUp) {
                    view.selectPrevious();
                } else if (key.getKeyType() == KeyType.ArrowDown) {
                    view.selectNext();
                } else if (key.getKeyType() == KeyType.Enter
                        || (key.getCharacter() != null && key.getCharacter() == ' ')) {
                    activateSelected();
                }
            }
        } catch (Exception e) {
        }

        // Mouse
        MouseEvent mouseEvent = gui.pollMouseEvent();
        if (mouseEvent != null && mouseEvent.getID() == MouseEvent.MOUSE_PRESSED) {
            int charX = mouseEvent.getX() / gui.getFontWidth();
            int charY = mouseEvent.getY() / gui.getFontHeight();

            for (int i = 0; i < 2; i++) {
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
        if (selected == 0) { // Back to Menu
            gameState.setPhase(GamePhase.MAIN_MENU);
        } else if (selected == 1) { // Quit
            System.exit(0);
        }
    }
}
