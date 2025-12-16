package com.ldts.pvs.view;

import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.game.GameState;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.List;

public class HUDView {
    private static final int HUD_Y = 1;
    private static final int HOTBAR_START_X = 10;
    private static final int HOTBAR_Y = 2;

    public void draw(TextGraphics graphics, GameState gameState) {
        drawSunCount(graphics, gameState.getSunCount());
        drawWaveInfo(graphics, gameState.getCurrentWave());
        drawHotbar(graphics, gameState);
        drawPlantLegend(graphics, gameState);
    }

    private void drawSunCount(TextGraphics graphics, int sunCount) {
        graphics.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        graphics.putString(2, HUD_Y, "☀ Sun: " + sunCount);
    }

    private void drawWaveInfo(TextGraphics graphics, int currentWave) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(20, HUD_Y, "Wave: " + currentWave);
    }

    private void drawPlantLegend(TextGraphics graphics, GameState gameState) {
        List<Class<? extends Plant>> hotbar = gameState.getHotbar();

        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        graphics.putString(210, 5, "=== PLANTS ===");

        for (int i = 0; i < hotbar.size(); i++) {
            String plantName = hotbar.get(i).getSimpleName();
            int y = 7 + i;

            // Highlight selected plant
            if (i == gameState.getSelectedHotbarIndex()) {
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                graphics.putString(210, y, "[" + (i + 1) + "] " + plantName);
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
                graphics.putString(210, y, " " + (i + 1) + "  " + plantName);
            }
        }

        // Shovel
        if (gameState.getSelectedHotbarIndex() == -1) {
            graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);
            graphics.putString(210, 7 + hotbar.size(), "[S] Shovel");
        } else {
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            graphics.putString(210, 7 + hotbar.size(), " S  Shovel");
        }
    }

    private void drawHotbar(TextGraphics graphics, GameState gameState) {
        List<Class<? extends Plant>> hotbar = gameState.getHotbar();
        int selectedIndex = gameState.getSelectedHotbarIndex();

        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(HOTBAR_START_X, HOTBAR_Y, "Hotbar:");

        for (int i = 0; i < hotbar.size(); i++) {
            int x = HOTBAR_START_X + 8 + (i * 4);

            // Highlight selected slot
            if (i == selectedIndex) {
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                graphics.putString(x, HOTBAR_Y, "[" + (i + 1) + "]");
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
                graphics.putString(x, HOTBAR_Y, " " + (i + 1) + " ");
            }
        }

        // Shovel indicator
        int shovelX = HOTBAR_START_X + 8 + (hotbar.size() * 4);
        if (selectedIndex == -1) {
            graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);
            graphics.putString(shovelX, HOTBAR_Y, "[S]");
        } else {
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            graphics.putString(shovelX, HOTBAR_Y, " S ");
        }

        // Instructions - moved to top right
        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        graphics.putString(150, HUD_Y, "Q: Quit | 1-9: Select | S: Shovel | Click: Place");
    }
}