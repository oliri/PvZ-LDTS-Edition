package com.ldts.pvs;

import com.ldts.pvs.controller.GameController;
import com.ldts.pvs.controller.menus.*;
import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.game.GamePhase;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.ArenaView;
import com.ldts.pvs.view.HUDView;
import com.ldts.pvs.view.LanternaGui;
import com.ldts.pvs.view.menus.*;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class Application {
    public static void main(String[] args) throws IOException {
        // Initialize
        GameState gameState = new GameState();
        LanternaGui gui = new LanternaGui(320, 250);

        // Menu components
        MainMenuView mainMenuView = new MainMenuView();
        MainMenuController mainMenuController = new MainMenuController(gameState, mainMenuView);

        PlantSelectionView plantSelectionView = new PlantSelectionView(gui.getSpriteLoader());
        PlantSelectionController plantSelectionController = new PlantSelectionController(gameState, plantSelectionView);

        InstructionsView instructionsView = new InstructionsView();
        InstructionsController instructionsController = new InstructionsController(gameState, instructionsView);

        ResultMenuView resultMenuView = new ResultMenuView();
        ResultMenuController resultMenuController = new ResultMenuController(gameState, resultMenuView);

        // Game components (created lazily when starting game)
        Arena arena = null;
        GameController gameController = null;
        ArenaView arenaView = null;
        HUDView hudView = null;

        // Main loop
        boolean running = true;
        long lastUpdate = System.currentTimeMillis();

        while (running) {
            long currentTime = System.currentTimeMillis();
            long deltaTime = currentTime - lastUpdate;

            if (deltaTime >= 50) { // ~20 FPS
                gui.clear();

                switch (gameState.getPhase()) {
                    case MAIN_MENU:
                        // Reset game state when in menu
                        arena = null;
                        gameController = null;

                        mainMenuController.processInput(gui);
                        mainMenuView.draw(gui.createTextGraphics());
                        break;

                    case PLANT_SELECTION:
                        plantSelectionController.processInput(gui);
                        plantSelectionView.draw(gui.createTextGraphics(), gameState);
                        break;

                    case INSTRUCTIONS:
                        instructionsController.processInput(gui);
                        instructionsView.draw(gui.createTextGraphics());
                        break;

                    case PLAYING:
                        // Initialize game components if first time
                        if (arena == null) {
                            arena = new Arena(12, 5, 5);
                            gameController = new GameController(arena, gameState);
                            arenaView = new ArenaView(gui.getSpriteLoader());
                            hudView = new HUDView();
                            gameController.startPlaying();
                            gameState.addSun(75); // Starting sun
                        }

                        gameController.processInput(gui);
                        gameController.update(deltaTime);
                        arenaView.draw(gui.createTextGraphics(), arena);
                        hudView.draw(gui.createTextGraphics(), gameState);
                        break;

                    case WON:
                    case LOST:
                        resultMenuController.processInput(gui);
                        resultMenuView.draw(gui.createTextGraphics(), gameState.getPhase());
                        break;
                }

                gui.refresh();
                lastUpdate = currentTime;
            }
        }

        gui.close();
    }
}