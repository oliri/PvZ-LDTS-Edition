package com.ldts.pvs;

import com.ldts.pvs.controller.GameController;
import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.entities.plants.impl.*;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.ArenaView;
import com.ldts.pvs.view.HUDView;
import com.ldts.pvs.view.LanternaGui;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;
import java.util.Arrays;

public class Application {
    public static void main(String[] args) throws IOException {
        // Create arena and game state
        Arena arena = new Arena(9, 5, 5);
        GameState gameState = new GameState();

        // Setup initial hotbar (9 plants for demo)
        gameState.setHotbar(Arrays.asList(
                Sunflower.class,
                Peashooter.class,
                WallNut.class,
                Repeater.class,
                SnowPea.class,
                Chomper.class,
                Torchwood.class,
                TallNut.class,
                PotatoMine.class));

        // Give lots of sun for testing
        gameState.addSun(9999);
        // Create GUI and views (large terminal to fit all 5 lanes)
        LanternaGui gui = new LanternaGui(320, 250);
        ArenaView arenaView = new ArenaView(gui.getSpriteLoader());
        HUDView hudView = new HUDView();

        // Create game controller
        GameController gameController = new GameController(arena, gameState);

        // Start playing (skip plant selection for demo)
        gameController.startPlaying();

        // Main game loop
        boolean running = true;
        long lastUpdate = System.currentTimeMillis();

        while (running) {
            long currentTime = System.currentTimeMillis();
            long deltaTime = currentTime - lastUpdate;

            if (deltaTime >= 50) { // ~20 FPS
                // Process input
                gameController.processInput(gui);

                // Update game logic
                gameController.update(deltaTime);

                // Render
                gui.clear();
                arenaView.draw(gui.createTextGraphics(), arena);
                hudView.draw(gui.createTextGraphics(), gameState);

                gui.refresh();

                lastUpdate = currentTime;
            }

            // Check for quit
            KeyStroke key = gui.getNextAction();
            if (key != null && key.getKeyType() == KeyType.Character &&
                    (key.getCharacter() == 'q' || key.getCharacter() == 'Q')) {
                running = false;
            }

            // Check game state
            if (gameState.getPhase() == GameState.GamePhase.WON) {
                gui.drawText(60, 25, "YOU WON!", "YELLOW");
                gui.refresh();
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    // Ignore
                }
                running = false;
            } else if (gameState.getPhase() == GameState.GamePhase.LOST) {
                gui.drawText(60, 25, "GAME OVER!", "RED");
                gui.refresh();
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    // Ignore
                }
                running = false;
            }

            try {
                Thread.sleep(10); // Prevent CPU overuse
            } catch (InterruptedException e) {
                break;
            }
        }

        gui.close();
    }
}
