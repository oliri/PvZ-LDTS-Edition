package com.ldts.pvs.view;

import com.ldts.pvs.model.entities.plants.impl.*;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlantSelectionView {
    private static final int START_X = 10;
    private static final int START_Y = 5;
    private static final int GRID_COLS = 5;

    private final List<Class<?>> availablePlants = Arrays.asList(
            Sunflower.class,
            TwinSunflower.class,
            Peashooter.class,
            Repeater.class,
            SnowPea.class,
            WallNut.class,
            TallNut.class,
            Chomper.class,
            Torchwood.class,
            PotatoMine.class);

    public void draw(TextGraphics graphics, List<Class<?>> selectedPlants) {
        drawTitle(graphics);
        drawAvailablePlants(graphics, selectedPlants);
        drawSelectedPlants(graphics, selectedPlants);
        drawInstructions(graphics);
    }

    private void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        graphics.putString(START_X, START_Y - 2, "=== PLANT SELECTION ===");
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(START_X, START_Y - 1, "Choose 9 plants for battle!");
    }

    private void drawAvailablePlants(TextGraphics graphics, List<Class<?>> selectedPlants) {
        graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
        graphics.putString(START_X, START_Y, "Available Plants:");

        for (int i = 0; i < availablePlants.size(); i++) {
            Class<?> plant = availablePlants.get(i);
            int row = i / GRID_COLS;
            int col = i % GRID_COLS;
            int x = START_X + (col * 20);
            int y = START_Y + 2 + (row * 2);

            boolean isSelected = selectedPlants.contains(plant);

            if (isSelected) {
                graphics.setForegroundColor(TextColor.ANSI.CYAN_BRIGHT);
                graphics.putString(x, y, "✓ " + (i + 1) + ". " + plant.getSimpleName());
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
                graphics.putString(x, y, "  " + (i + 1) + ". " + plant.getSimpleName());
            }
        }
    }

    private void drawSelectedPlants(TextGraphics graphics, List<Class<?>> selectedPlants) {
        int y = START_Y + 10;
        graphics.setForegroundColor(TextColor.ANSI.YELLOW);
        graphics.putString(START_X, y, "Selected: " + selectedPlants.size() + "/9");

        for (int i = 0; i < 9; i++) {
            int x = START_X + (i * 12);
            if (i < selectedPlants.size()) {
                graphics.setForegroundColor(TextColor.ANSI.GREEN);
                graphics.putString(x, y + 1, "[" + (i + 1) + "] " + selectedPlants.get(i).getSimpleName());
            } else {
                graphics.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                graphics.putString(x, y + 1, "[" + (i + 1) + "] Empty");
            }
        }
    }

    private void drawInstructions(TextGraphics graphics) {
        int y = START_Y + 14;
        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        graphics.putString(START_X, y, "Press 1-9 to toggle plant selection");
        graphics.putString(START_X, y + 1, "Press ENTER when ready (9 plants required)");
        graphics.putString(START_X, y + 2, "Press ESC to quit");
    }

    public List<Class<?>> getAvailablePlants() {
        return new ArrayList<>(availablePlants);
    }
}