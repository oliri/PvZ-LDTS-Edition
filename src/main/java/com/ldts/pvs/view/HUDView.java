package com.ldts.pvs.view;

import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.plants.PlantCosts;
import com.ldts.pvs.model.game.GameState;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.List;

public class HUDView {
    private static final int HUD_Y = 1;
    private static final int HOTBAR_Y = 3;
    private static final int HOTBAR_START_X = 2;

    public void draw(TextGraphics graphics, GameState gameState) {
        drawGameInfo(graphics, gameState);
        drawHorizontalHotbar(graphics, gameState);
    }

    private void drawGameInfo(TextGraphics graphics, GameState gameState) {
        // Sun count
        graphics.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        graphics.putString(2, HUD_Y, "☀ Sun: " + gameState.getSunCount());

        // Selected plant cost (if any)
        if (gameState.getSelectedPlant() != null) {
            int cost = PlantCosts.getCost(gameState.getSelectedPlant());
            graphics.setForegroundColor(TextColor.ANSI.CYAN);
            graphics.putString(18, HUD_Y, "Cost: " + cost);
        }

        // Wave info
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(32, HUD_Y, "Wave: " + gameState.getCurrentWave());

        // Quit instruction
        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        graphics.putString(150, HUD_Y, "Q: Quit | Click/1-9: Select | S: Shovel");
    }

    private void drawHorizontalHotbar(TextGraphics graphics, GameState gameState) {
        List<Class<? extends Plant>> hotbar = gameState.getHotbar();
        int selectedIndex = gameState.getSelectedHotbarIndex();

        // Draw separator
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(HOTBAR_START_X, HOTBAR_Y - 1,
                "═══════════════════════════════════════════════════════════════════════════════════════════");

        int x = HOTBAR_START_X;

        // Draw each plant slot (large clickable area)
        for (int i = 0; i < hotbar.size(); i++) {
            String plantName = hotbar.get(i).getSimpleName();
            String slotText = String.format("%d:%-11s", (i + 1),
                    plantName.substring(0, Math.min(11, plantName.length())));

            // Highlight selected slot
            if (i == selectedIndex) {
                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                graphics.putString(x, HOTBAR_Y, "[" + slotText + "]");
            } else {
                graphics.setForegroundColor(TextColor.ANSI.WHITE);
                graphics.putString(x, HOTBAR_Y, " " + slotText + " ");
            }

            x += 15; // 15 chars per slot (large for easy clicking)
        }

        // Draw shovel slot
        String shovelText = "S:Shovel    ";
        if (selectedIndex == -1) {
            graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);
            graphics.putString(x, HOTBAR_Y, "[" + shovelText + "]");
        } else {
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            graphics.putString(x, HOTBAR_Y, " " + shovelText + " ");
        }
    }

    // Expose constants for InputController
    public static int getHotbarY() {
        return HOTBAR_Y;
    }

    public static int getHotbarStartX() {
        return HOTBAR_START_X;
    }

    public static int getSlotWidth() {
        return 15; // Each slot is 15 chars wide
    }
}