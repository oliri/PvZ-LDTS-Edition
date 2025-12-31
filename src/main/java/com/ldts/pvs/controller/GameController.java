package com.ldts.pvs.controller;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.game.GameState;

public class GameController {
    private final Arena arena;
    private final GameState gameState;
    private final InputController inputController;
    private final WaveController waveController;
    private final CollisionController collisionController;

    private long lastUpdateTime;
    private boolean running;

    public GameController(Arena arena, GameState gameState) {
        this.arena = arena;
        this.gameState = gameState;
        this.inputController = new InputController(arena, gameState);
        this.waveController = new WaveController(arena);
        this.collisionController = new CollisionController();
        this.lastUpdateTime = System.currentTimeMillis();
        this.running = false;
    }

    public void run() {
        running = true;
        lastUpdateTime = System.currentTimeMillis();

        while (running) {
            long currentTime = System.currentTimeMillis();
            long deltaTime = currentTime - lastUpdateTime;

            if (deltaTime >= 16) {
                update(deltaTime);
                lastUpdateTime = currentTime;
            }

            try {
                Thread.sleep(1); // Prevent CPU overuse
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void update(long deltaTime) {
        switch (gameState.getPhase()) {
            case PLANT_SELECTION:
                // Waiting for player to select plants
                break;

            case PLAYING:
                updatePlaying(deltaTime);
                break;

            case WON:
            case LOST:
                // Game over
                running = false;
                break;
        }
    }

    public void processInput(com.ldts.pvs.view.LanternaGui gui) {
        try {
            // Handle keyboard from Lanterna
            com.googlecode.lanterna.input.KeyStroke key = gui.getNextAction();
            if (key != null && key.getKeyType() == com.googlecode.lanterna.input.KeyType.Character) {
                char ch = key.getCharacter();
                if (ch == 'q' || ch == 'Q') {
                    gameState.setPhase(com.ldts.pvs.model.game.GamePhase.MAIN_MENU);
                    return;
                }
                inputController.handleKeyPress(ch);
            }
        } catch (java.io.IOException e) {
            // Ignore
        }

        // Handle mouse from AWT (Lanterna doesn't support mouse natively)
        java.awt.event.MouseEvent mouseEvent = gui.pollMouseEvent();
        if (mouseEvent != null && mouseEvent.getID() == java.awt.event.MouseEvent.MOUSE_PRESSED) {
            // Use actual font metrics for accurate conversion
            int charX = mouseEvent.getX() / gui.getFontWidth();
            int charY = mouseEvent.getY() / gui.getFontHeight();

            inputController.handleMouseClick(charX, charY);
        }
    }

    private void updatePlaying(long deltaTime) {
        // Update wave controller
        waveController.update(System.currentTimeMillis());

        // Update all lanes
        for (Lane lane : arena.getLanes()) {
            // Update plants
            lane.getPlants().forEach(plant -> plant.update(deltaTime));

            // Update zombies with current time (not delta!)
            long currentTime = System.currentTimeMillis();
            lane.getZombies().forEach(zombie -> zombie.update(currentTime));

            // Update projectiles
            lane.getProjectiles().forEach(projectile -> projectile.update(deltaTime));

            // Update lawnmower
            if (lane.getLawnMower() != null) {
                lane.getLawnMower().update(deltaTime);
            }
        }

        // Update suns
        arena.getSuns().forEach(sun -> sun.update(deltaTime));

        // Check collisions
        checkCollisions();

        // Check win/lose conditions
        checkGameConditions();

        // Remove dead entities
        for (Lane lane : arena.getLanes()) {
            lane.getPlants().removeIf(plant -> !plant.isAlive());
            lane.getZombies().removeIf(zombie -> !zombie.isAlive());
            lane.getProjectiles().removeIf(projectile -> !projectile.isAlive());
        }
        arena.getSuns().removeIf(sun -> !sun.isAlive());
    }

    private void checkCollisions() {
        for (Lane lane : arena.getLanes()) {
            collisionController.checkCollisions(lane);
        }
    }

    private void checkGameConditions() {
        // Check if wave is complete and ready for next
        if (waveController.isWaveComplete() && waveController.canStartNextWave()) {
            int nextWave = waveController.getCurrentWave() + 1;
            if (nextWave > 14) {
                gameState.win();
            } else {
                waveController.startWave(nextWave);
                gameState.nextWave();
            }
        }

        // Check if any zombie reached the end without lawnmower
        for (Lane lane : arena.getLanes()) {
            for (var zombie : lane.getZombies()) {
                if (zombie.getPosition().getX() < -2 && zombie.isAlive()) {
                    // Zombie got past lawnmower
                    gameState.lose();
                    return;
                }
            }
        }
    }

    public void startPlaying() {
        gameState.startPlaying();
        waveController.startWave(1);
    }

    public void stop() {
        running = false;
    }

    // Getters for controllers
    public InputController getInputController() {
        return inputController;
    }

    public WaveController getWaveController() {
        return waveController;
    }

    public CollisionController getCollisionController() {
        return collisionController;
    }

    public GameState getGameState() {
        return gameState;
    }

    public Arena getArena() {
        return arena;
    }
}