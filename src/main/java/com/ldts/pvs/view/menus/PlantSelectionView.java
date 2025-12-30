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
    private static final int GRID_START_X = 20; // Moved left to fit larger grid
    private static final int GRID_START_Y = 8;
    private static final int CELL_WIDTH = 24; // Wider for 16px sprite + margins
    private static final int CELL_HEIGHT = 20; // Taller for 16px sprite + text
    private static final int COLS = 5;

    private int selectedRow = 0;
    private int selectedCol = 0;

    private final SpriteImageLoader spriteLoader;
    private final List<Class<? extends Plant>> allPlants = new ArrayList<>();

    public PlantSelectionView(SpriteImageLoader spriteLoader) {
        this.spriteLoader = spriteLoader;

        // Add all available plants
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
        // Title with highlighted plant cost
        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        String title = "SELECT YOUR PLANTS (" + gameState.getSelectedPlants().size() + "/9)";

        // Show cost of currently highlighted plant
        Class<? extends Plant> highlighted = getSelectedPlant();
        if (highlighted != null) {
            int cost = PlantCosts.getCost(highlighted);
            title += "    Cost: " + cost + " sun";
        }
        title += " - Press R when ready";
        graphics.putString(GRID_START_X, 5, title);

        // Grid
        for (int i = 0; i < allPlants.size(); i++) {
            int row = i / COLS;
            int col = i % COLS;
            int x = GRID_START_X + col * CELL_WIDTH;
            int y = GRID_START_Y + row * CELL_HEIGHT;

            Class<? extends Plant> plantClass = allPlants.get(i);
            boolean isSelected = gameState.isPlantSelected(plantClass);
            boolean isHighlighted = (row == selectedRow && col == selectedCol);

            // Border color
            if (isHighlighted) {
                graphics.setForegroundColor(TextColor.ANSI.YELLOW);
            } else if (isSelected) {
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
            }

            // Draw tall box
            graphics.putString(x, y, "┌──────────────────────┐");
            for (int dy = 1; dy < CELL_HEIGHT - 1; dy++) {
                graphics.putString(x, y + dy, "│                      │");
            }
            graphics.putString(x, y + CELL_HEIGHT - 1, "└──────────────────────┘");

            // Load and draw sprite (centered)
            String spriteName = getSpriteName(plantClass);
            BufferedImage sprite = spriteLoader.loadSprite(spriteName);
            if (sprite != null) {
                // Center sprite in cell
                // Cell inner width 22, height 18. Sprite 16x16.
                // X offset: (22-16)/2 = 3 -> x + 1 + 3 = x + 4
                // Y offset: (18-16)/2 = 1 -> y + 1 + 1 = y + 2
                spriteLoader.drawSprite(graphics, sprite, x + 4, y + 2);
            } else {
                graphics.putString(x + 10, y + 8, "?");
            }

            // Plant name at bottom
            String name = plantClass.getSimpleName();
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            graphics.putString(x + 2, y + CELL_HEIGHT - 2, name.substring(0, Math.min(20, name.length())));

            // Selection number in top-left
            if (isSelected) {
                int num = gameState.getPlantSelectionNumber(plantClass);
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                graphics.putString(x + 1, y, String.valueOf(num));
            }
        }
    }

    private String getSpriteName(Class<? extends Plant> plantClass) {
        String name = plantClass.getSimpleName();
        // Lowercase first letter to match file names (e.g. TwinSunflower ->
        // twinSunflower.png)
        String fileName = Character.toLowerCase(name.charAt(0)) + name.substring(1) + ".png";
        return "com/ldts/pvs/resources/sprites/plants/" + fileName;
    }

    public void moveSelection(int dr, int dc) {
        selectedRow += dr;
        selectedCol += dc;

        int totalPlants = allPlants.size();
        int rows = (totalPlants + COLS - 1) / COLS;

        // Wrap around
        if (selectedRow < 0)
            selectedRow = rows - 1;
        if (selectedRow >= rows)
            selectedRow = 0;
        if (selectedCol < 0)
            selectedCol = COLS - 1;
        if (selectedCol >= COLS)
            selectedCol = 0;

        // Bounds check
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
