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
        // Handle keyboard - process ALL pending keys
        try {
            com.googlecode.lanterna.input.KeyStroke key;
            while ((key = gui.getNextAction()) != null) {
                if (key.getKeyType() == com.googlecode.lanterna.input.KeyType.Character) {
                    inputController.handleKeyPress(key.getCharacter());
                }
            }
        } catch (Exception e) {
            // Ignore
        }

        // Handle mouse
        java.awt.event.MouseEvent mouseEvent = gui.pollMouseEvent();
        if (mouseEvent != null) {
            // Font size 10 monospaced ≈ 6 pixels wide, 12 pixels tall
            int charX = mouseEvent.getX() / 6;
            int charY = mouseEvent.getY() / 12;

            System.out.println("Mouse click: pixel(" + mouseEvent.getX() + "," + mouseEvent.getY() +
                    ") → char(" + charX + "," + charY + ")");

            inputController.handleMouseClick(charX, charY);
        }
    }

    private void updatePlaying(long deltaTime) {
        // Update wave controller
        waveController.update(System.currentTimeMillis());

        // Update all entities
        updateEntities(deltaTime);

        // Check collisions
        checkCollisions();

        // Check win/lose conditions
        checkGameConditions();
    }

    private void updateEntities(long deltaTime) {
        for (Lane lane : arena.getLanes()) {
            // Update plants
            lane.getPlants().forEach(plant -> plant.update(deltaTime));

            // Update zombies
            lane.getZombies().forEach(zombie -> zombie.update(deltaTime));

            // Update projectiles
            lane.getProjectiles().forEach(projectile -> projectile.update(deltaTime));

            // Update lawnmower
            lane.getLawnMower().update(deltaTime);

            // Remove dead entities
            lane.getPlants().removeIf(plant -> !plant.isAlive());
            lane.getZombies().removeIf(zombie -> !zombie.isAlive());
            lane.getProjectiles().removeIf(projectile -> !projectile.isAlive());
        }

        // Update suns
        arena.getSuns().forEach(sun -> sun.update(deltaTime));
        arena.getSuns().removeIf(sun -> !sun.isAlive());
    }

    private void checkCollisions() {
        for (Lane lane : arena.getLanes()) {
            collisionController.checkCollisions(lane);
        }
    }

    private void checkGameConditions() {
        // Check if wave is complete
        if (waveController.isWaveComplete()) {
            // Start next wave or win
            int nextWave = waveController.getCurrentWave() + 1;
            if (nextWave > 10) { // Example: 10 waves to win
                gameState.win();
            } else {
                waveController.startWave(nextWave);
                gameState.nextWave();
            }
        }

        // Check if any zombie reached the end without lawnmower
        for (Lane lane : arena.getLanes()) {
            for (var zombie : lane.getZombies()) {
                if (zombie.getPosition().getX() < -5 && zombie.isAlive()) {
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
