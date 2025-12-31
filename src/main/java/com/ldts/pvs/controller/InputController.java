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

    
    public void handleMouseClick(int screenX, int screenY) {
        
        if (isClickingHotbar(screenX, screenY)) {
            int hotbarIndex = getHotbarIndex(screenX, screenY);
            selectFromHotbar(hotbarIndex);
            return;
        }

        
        Sun clickedSun = getSunAtPosition(screenX, screenY);
        if (clickedSun != null) {
            collectSun(clickedSun);
            return;
        }

        
        Position tilePos = getTilePosition(screenX, screenY);
        if (tilePos != null) {
            managePlants(tilePos);
        }
    }

    
    public void handleKeyPress(char key) {
        if (key >= '1' && key <= '9') {
            int index = key - '1';
            selectFromHotbar(index);
        } else if (key == 'S' || key == 's') {
            gameState.selectShovel();
        }
    }

    
    private void selectFromHotbar(int index) {
        if (index == -1) {
            gameState.selectShovel();
        } else if (index >= 0 && index < gameState.getHotbar().size()) {
            gameState.selectHotbarSlot(index);
        }
    }

    private void managePlants(Position position) {
        if (gameState.isShovelSelected()) {
            
            arena.removePlant(position);
        } else {
            
            Class<? extends Plant> plantClass = gameState.getSelectedPlant();
            if (plantClass == null) {
                return; 
            }

            try {
                
                Constructor<? extends Plant> constructor = plantClass.getConstructor(Position.class);
                Plant plant = constructor.newInstance(position);

                
                if (!gameState.spendSun(plant.getCost())) {
                    return; 
                }

                
                if (!arena.canPlacePlant(position)) {
                    gameState.addSun(plant.getCost()); 
                    return;
                }

                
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

    
    private static final int TILE_WIDTH = 16;
    private static final int TILE_HEIGHT = 16;
    private static final int GRID_START_X = 10;
    private static final int GRID_START_Y = 5;

    
    private static final int HOTBAR_Y = 3;
    private static final int HOTBAR_START_X = 2;
    private static final int SLOT_WIDTH = 15;

    private boolean isClickingHotbar(int screenX, int screenY) {
        
        if (screenY != HOTBAR_Y) {
            return false;
        }

        int totalSlots = gameState.getHotbar().size() + 1; 
        int hotbarEndX = HOTBAR_START_X + (totalSlots * SLOT_WIDTH);

        return screenX >= HOTBAR_START_X && screenX < hotbarEndX;
    }

    private int getHotbarIndex(int screenX, int screenY) {
        if (!isClickingHotbar(screenX, screenY)) {
            return -1;
        }

        int relativeX = screenX - HOTBAR_START_X;
        int slotIndex = relativeX / SLOT_WIDTH;

        
        if (slotIndex >= 0 && slotIndex < gameState.getHotbar().size()) {
            return slotIndex;
        }

        
        if (slotIndex == gameState.getHotbar().size()) {
            return -1; 
        }

        return -1;
    }

    private Sun getSunAtPosition(int screenX, int screenY) {
        for (Sun sun : arena.getSuns()) {
            int sunX = GRID_START_X + (sun.getPosition().getX() * TILE_WIDTH);
            int sunY = GRID_START_Y + (sun.getPosition().getY() * TILE_HEIGHT);

            
            if (screenX >= sunX && screenX < sunX + 16 &&
                    screenY >= sunY && screenY < sunY + 16) {
                return sun;
            }
        }
        return null;
    }

    private Position getTilePosition(int screenX, int screenY) {
        
        int relativeX = screenX - GRID_START_X;
        int relativeY = screenY - GRID_START_Y;

        int tileX = relativeX / TILE_WIDTH;
        int tileY = relativeY / TILE_HEIGHT;

        
        if (tileX >= 0 && tileX < 12 && tileY >= 0 && tileY < arena.getNumLanes()) {
            return new Position(tileX, tileY);
        }

        return null;
    }
}