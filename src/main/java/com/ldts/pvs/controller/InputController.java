package com.ldts.pvs.controller;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.arena.Sun;
import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.game.GameState;

import java.lang.reflect.Constructor;

public class InputController {
    private final Arena arena;
    private final GameState gameState;

    public InputController(Arena arena, GameState gameState) {
        this.arena = arena;
        this.gameState = gameState;
    }

    // Handle mouse click
    public void handleMouseClick(int screenX, int screenY) {
        // Convert screen coordinates to game coordinates
        // This will depend on UI layout

        // Check if clicking hotbar
        if (isClickingHotbar(screenX, screenY)) {
            int hotbarIndex = getHotbarIndex(screenX, screenY);
            selectFromHotbar(hotbarIndex);
            return;
        }

        // Check if clicking sun
        Sun clickedSun = getSunAtPosition(screenX, screenY);
        if (clickedSun != null) {
            collectSun(clickedSun);
            return;
        }

        // Check if clicking tile
        Position tilePos = getTilePosition(screenX, screenY);
        if (tilePos != null) {
            managePlants(tilePos);
        }
    }

    // Handle Keyboard input
    public void handleKeyPress(char key) {
        if (key >= '1' && key <= '9') {
            int index = key - '1';
            selectFromHotbar(index);
        } else if (key == 'S' || key == 's') {
            gameState.selectShovel();
        }
    }

    // Select plant from hotbar
    private void selectFromHotbar(int index) {
        if (index == -1) {
            gameState.selectShovel();
        } else if (index >= 0 && index < gameState.getHotbar().size()) {
            gameState.selectHotbarSlot(index);
        }
    }

    private void managePlants(Position position) {
        if (gameState.isShovelSelected()) {
            // Remove plant
            arena.removePlant(position);
        } else {
            // Place plant
            Class<? extends Plant> plantClass = gameState.getSelectedPlant();
            if (plantClass == null) {
                return; // No plant selected
            }

            try {
                // Get plant cost
                Constructor<? extends Plant> constructor = plantClass.getConstructor(Position.class);
                Plant plant = constructor.newInstance(position);

                // Check if can afford
                if (!gameState.spendSun(plant.getCost())) {
                    return; // Not enough sun
                }

                // Check if can place
                if (!arena.canPlacePlant(position)) {
                    gameState.addSun(plant.getCost()); // Refund
                    return;
                }

                // Place the plant
                arena.placePlant(plant, position);

            } catch (Exception e) {
                System.err.println("Error placing plant: " + e.getMessage());
            }
        }
    }

    private void collectSun(Sun sun) {
        gameState.addSun(sun.getValue());
        arena.removeSun(sun);
    }

    // Helper methods - These will be implemented based on UI
    private boolean isClickingHotbar(int screenX, int screenY) {
        // TODO: Implement based on UI layout
        return false;
    }

    private int getHotbarIndex(int screenX, int screenY) {
        // TODO: Implement based on UI layout
        return -1;
    }

    private Sun getSunAtPosition(int screenX, int screenY) {
        // TODO: Check if clicking on a sun
        return null;
    }

    private Position getTilePosition(int screenX, int screenY) {
        // TODO: Convert screen coords to tile position
        return null;
    }
}