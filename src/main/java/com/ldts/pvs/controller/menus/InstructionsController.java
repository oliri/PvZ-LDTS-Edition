package com.ldts.pvs.controller.menus;

import com.ldts.pvs.model.game.GamePhase;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.InstructionsView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class InstructionsController {
    private final GameState gameState;
    private final InstructionsView view;

    public InstructionsController(GameState gameState, InstructionsView view) {
        this.gameState = gameState;
        this.view = view;
    }

    public void processInput(LanternaGui gui) {
        try {
            // Keyboard - Enter, Esc, or Backspace to go back
            KeyStroke key = gui.getNextAction();
            if (key != null) {
                if (key.getKeyType() == KeyType.Enter ||
                        key.getKeyType() == KeyType.Escape ||
                        key.getKeyType() == KeyType.Backspace) {
                    gameState.setPhase(GamePhase.MAIN_MENU);
                    return;
                }
            }
        } catch (Exception e) {
        }

        // Mouse
        java.awt.event.MouseEvent mouseEvent = gui.pollMouseEvent();
        if (mouseEvent != null && mouseEvent.getID() == java.awt.event.MouseEvent.MOUSE_PRESSED) {
            int charX = mouseEvent.getX() / gui.getFontWidth();
            int charY = mouseEvent.getY() / gui.getFontHeight();

            if (view.isClickingBack(charX, charY)) {
                gameState.setPhase(GamePhase.MAIN_MENU);
            }
        }
    }
}
