package com.ldts.pvs.view.menus;

import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.plants.PlantCosts;
import com.ldts.pvs.model.entities.plants.impl.*;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class PlantSelectionView {
    private static final int GRID_START_X = 20; 
    private static final int GRID_START_Y = 8;
    private static final int CELL_WIDTH = 24; 
    private static final int CELL_HEIGHT = 20; 
    private static final int COLS = 5;

    private int selectedRow = 0;
    private int selectedCol = 0;

    private final SpriteImageLoader spriteLoader;
    private final List<Class<? extends Plant>> allPlants = new ArrayList<>();

    public PlantSelectionView(SpriteImageLoader spriteLoader) {
        this.spriteLoader = spriteLoader;

        
        allPlants.add(Sunflower.class);
        allPlants.add(TwinSunflower.class);
        allPlants.add(Peashooter.class);
        allPlants.add(Repeater.class);
        allPlants.add(SnowPea.class);
        allPlants.add(WallNut.class);
        allPlants.add(TallNut.class);
        allPlants.add(Chomper.class);
        allPlants.add(Torchwood.class);
        allPlants.add(PotatoMine.class);
    }

    public void draw(TextGraphics graphics, GameState gameState) {
        
        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        String title = "SELECT YOUR PLANTS (" + gameState.getSelectedPlants().size() + "/9)";

        
        Class<? extends Plant> highlighted = getSelectedPlant();
        if (highlighted != null) {
            int cost = PlantCosts.getCost(highlighted);
            title += "    Cost: " + cost + " sun";
        }
        title += " - Press R when ready";
        graphics.putString(GRID_START_X, 5, title);

        
        for (int i = 0; i < allPlants.size(); i++) {
            int row = i / COLS;
            int col = i % COLS;
            int x = GRID_START_X + col * CELL_WIDTH;
            int y = GRID_START_Y + row * CELL_HEIGHT;

            Class<? extends Plant> plantClass = allPlants.get(i);
            boolean isSelected = gameState.isPlantSelected(plantClass);
            boolean isHighlighted = (row == selectedRow && col == selectedCol);

            
            if (isHighlighted) {
                graphics.setForegroundColor(TextColor.ANSI.YELLOW);
            } else if (isSelected) {
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
            }

            
            graphics.putString(x, y, "┌──────────────────────┐");
            for (int dy = 1; dy < CELL_HEIGHT - 1; dy++) {
                graphics.putString(x, y + dy, "│                      │");
            }
            graphics.putString(x, y + CELL_HEIGHT - 1, "└──────────────────────┘");

            
            String spriteName = getSpriteName(plantClass);
            BufferedImage sprite = spriteLoader.loadSprite(spriteName);
            if (sprite != null) {
                
                
                
                
                spriteLoader.drawSprite(graphics, sprite, x + 4, y + 2);
            } else {
                graphics.putString(x + 10, y + 8, "?");
            }

            
            String name = plantClass.getSimpleName();
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            graphics.putString(x + 2, y + CELL_HEIGHT - 2, name.substring(0, Math.min(20, name.length())));

            
            if (isSelected) {
                int num = gameState.getPlantSelectionNumber(plantClass);
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                graphics.putString(x + 1, y, String.valueOf(num));
            }
        }
    }

    private String getSpriteName(Class<? extends Plant> plantClass) {
        String name = plantClass.getSimpleName();
        
        
        String fileName = Character.toLowerCase(name.charAt(0)) + name.substring(1) + ".png";
        return "com/ldts/pvs/resources/sprites/plants/" + fileName;
    }

    public void moveSelection(int dr, int dc) {
        selectedRow += dr;
        selectedCol += dc;

        int totalPlants = allPlants.size();
        int rows = (totalPlants + COLS - 1) / COLS;

        
        if (selectedRow < 0)
            selectedRow = rows - 1;
        if (selectedRow >= rows)
            selectedRow = 0;
        if (selectedCol < 0)
            selectedCol = COLS - 1;
        if (selectedCol >= COLS)
            selectedCol = 0;

        
        int index = selectedRow * COLS + selectedCol;
        if (index >= totalPlants) {
            selectedRow = 0;
            selectedCol = 0;
        }
    }

    public Class<? extends Plant> getSelectedPlant() {
        int index = selectedRow * COLS + selectedCol;
        if (index < allPlants.size()) {
            return allPlants.get(index);
        }
        return null;
    }

    public Class<? extends Plant> getPlantAt(int x, int y) {
        for (int i = 0; i < allPlants.size(); i++) {
            int row = i / COLS;
            int col = i % COLS;
            int cellX = GRID_START_X + col * CELL_WIDTH;
            int cellY = GRID_START_Y + row * CELL_HEIGHT;

            if (x >= cellX && x < cellX + CELL_WIDTH && y >= cellY && y < cellY + CELL_HEIGHT) {
                return allPlants.get(i);
            }
        }
        return null;
    }

    public boolean isClickingReady(int x, int y) {
        return false;
    }
}
