package com.ldts.pvs.view;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.zombies.Zombie;
import com.ldts.pvs.model.game.GameState;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class GameView {
    private final LanternaGui gui;

    public GameView(LanternaGui gui) {
        this.gui = gui;
    }

    public void draw(Arena arena, GameState gameState) {
        TextGraphics graphics = gui.createTextGraphics();

        
        graphics.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        graphics.putString(2, 1, "=== PLANTS VS ZOMBIES ===");

        
        graphics.setForegroundColor(TextColor.ANSI.YELLOW);
        graphics.putString(2, 2, "Sun: " + gameState.getSunCount());

        
        drawGrid(graphics, arena);

        
        drawEntities(graphics, arena);

        
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(2, 25, "Press 'q' to quit");
    }

    private void drawGrid(TextGraphics graphics, Arena arena) {
        graphics.setForegroundColor(TextColor.ANSI.GREEN);

        int startX = 5;
        int startY = 5;

        
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 9; col++) {
                int x = startX + (col * 4);
                int y = startY + (row * 3);

                
                graphics.putString(x, y, "[  ]");
            }
        }
    }

    private void drawEntities(TextGraphics graphics, Arena arena) {
        int startX = 5;
        int startY = 5;

        for (int i = 0; i < arena.getNumLanes(); i++) {
            Lane lane = arena.getLane(i);

            
            graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);
            int lawnY = startY + (i * 3);
            graphics.putString(1, lawnY, "M");

            
            for (Plant plant : lane.getPlants()) {
                int x = startX + (plant.getPosition().getX() * 4) + 1;
                int y = startY + (plant.getPosition().getY() * 3);

                graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                String symbol = plant.getClass().getSimpleName().substring(0, 1);
                graphics.putString(x, y, symbol);
            }

            
            for (Zombie zombie : lane.getZombies()) {
                int x = startX + (zombie.getPosition().getX() * 4) + 1;
                int y = startY + (zombie.getPosition().getY() * 3);

                graphics.setForegroundColor(TextColor.ANSI.RED);
                graphics.putString(x, y, "Z");
            }
        }
    }
}
