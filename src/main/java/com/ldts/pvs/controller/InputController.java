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
        // Check if clicking hotbar (horizontal)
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

    // Layout constants (must match views!)
    private static final int TILE_WIDTH = 16;
    private static final int TILE_HEIGHT = 16;
    private static final int GRID_START_X = 10;
    private static final int GRID_START_Y = 5;

    // Horizontal hotbar (must match HUDView!)
    private static final int HOTBAR_Y = 3;
    private static final int HOTBAR_START_X = 2;
    private static final int SLOT_WIDTH = 15;

    private boolean isClickingHotbar(int screenX, int screenY) {
        // Check if clicking on hotbar line
        if (screenY != HOTBAR_Y) {
            return false;
        }

        int totalSlots = gameState.getHotbar().size() + 1; // +1 for shovel
        int hotbarEndX = HOTBAR_START_X + (totalSlots * SLOT_WIDTH);

        return screenX >= HOTBAR_START_X && screenX < hotbarEndX;
    }

    private int getHotbarIndex(int screenX, int screenY) {
        if (!isClickingHotbar(screenX, screenY)) {
            return -1;
        }

        int relativeX = screenX - HOTBAR_START_X;
        int slotIndex = relativeX / SLOT_WIDTH;

        // Check if it's a plant slot
        if (slotIndex >= 0 && slotIndex < gameState.getHotbar().size()) {
            return slotIndex;
        }

        // Check if it's the shovel slot (last slot)
        if (slotIndex == gameState.getHotbar().size()) {
            return -1; // -1 represents shovel
        }

        return -1;
    }

    private Sun getSunAtPosition(int screenX, int screenY) {
        for (Sun sun : arena.getSuns()) {
            int sunX = GRID_START_X + (sun.getPosition().getX() * TILE_WIDTH);
            int sunY = GRID_START_Y + (sun.getPosition().getY() * TILE_HEIGHT);

            // Check if click within sun bounds (assume 16x16 sun sprite)
            if (screenX >= sunX && screenX < sunX + 16 &&
                    screenY >= sunY && screenY < sunY + 16) {
                return sun;
            }
        }
        return null;
    }

    private Position getTilePosition(int screenX, int screenY) {
        // Calculate relative position from grid start
        int relativeX = screenX - GRID_START_X;
        int relativeY = screenY - GRID_START_Y;

        int tileX = relativeX / TILE_WIDTH;
        int tileY = relativeY / TILE_HEIGHT;

        // Validate tile position (12 columns now)
        if (tileX >= 0 && tileX < 12 && tileY >= 0 && tileY < arena.getNumLanes()) {
            return new Position(tileX, tileY);
        }

        return null;
    }
}