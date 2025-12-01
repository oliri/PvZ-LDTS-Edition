package com.ldts.pvs.view;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.view.renderers.*;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class ArenaView {
    private final PlantRenderer plantRenderer;
    private final ZombieRenderer zombieRenderer;
    private final ProjectileRenderer projectileRenderer;
    private final SunRenderer sunRenderer;
    private final LawnMowerRenderer lawnMowerRenderer;

    private static final int TILE_WIDTH = 32; // 32x32 sprites
    private static final int TILE_HEIGHT = 32;
    private static final int GRID_START_X = 10;
    private static final int GRID_START_Y = 5;

    public ArenaView(SpriteImageLoader spriteLoader) {
        this.plantRenderer = new PlantRenderer(spriteLoader);
        this.zombieRenderer = new ZombieRenderer(spriteLoader);
        this.projectileRenderer = new ProjectileRenderer(spriteLoader);
        this.sunRenderer = new SunRenderer(spriteLoader);
        this.lawnMowerRenderer = new LawnMowerRenderer(spriteLoader);
    }

    public void draw(TextGraphics graphics, Arena arena) {
        drawGrid(graphics, arena);
        drawLanes(graphics, arena);
        drawSuns(graphics, arena);
    }

    private void drawGrid(TextGraphics graphics, Arena arena) {
        // Draw lawn grid
        graphics.setForegroundColor(TextColor.ANSI.GREEN);

        for (int row = 0; row < arena.getNumLanes(); row++) {
            for (int col = 0; col < 9; col++) {
                int x = GRID_START_X + (col * TILE_WIDTH);
                int y = GRID_START_Y + (row * TILE_HEIGHT);

                // Draw tile border (optional - can remove for cleaner look)
                if (col == 0 || row == 0) {
                    graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
                } else {
                    graphics.setForegroundColor(TextColor.ANSI.GREEN);
                }
            }
        }
    }

    private void drawLanes(TextGraphics graphics, Arena arena) {
        for (int i = 0; i < arena.getNumLanes(); i++) {
            Lane lane = arena.getLane(i);
            int laneY = GRID_START_Y + (i * TILE_HEIGHT);

            // Draw lawnmower
            lawnMowerRenderer.render(graphics, lane.getLawnMower(), GRID_START_X, laneY);

            // Draw plants
            lane.getPlants().forEach(plant -> {
                int x = GRID_START_X + (plant.getPosition().getX() * TILE_WIDTH);
                int y = GRID_START_Y + (plant.getPosition().getY() * TILE_HEIGHT);
                plantRenderer.render(graphics, plant, x, y);
            });

            // Draw zombies
            lane.getZombies().forEach(zombie -> {
                int x = GRID_START_X + (zombie.getPosition().getX() * TILE_WIDTH);
                int y = GRID_START_Y + (zombie.getPosition().getY() * TILE_HEIGHT);
                zombieRenderer.render(graphics, zombie, x, y);
            });

            // Draw projectiles
            lane.getProjectiles().forEach(projectile -> {
                int x = GRID_START_X + (projectile.getPosition().getX() * TILE_WIDTH);
                int y = GRID_START_Y + (projectile.getPosition().getY() * TILE_HEIGHT);
                projectileRenderer.render(graphics, projectile, x, y);
            });
        }
    }

    private void drawSuns(TextGraphics graphics, Arena arena) {
        arena.getSuns().forEach(sun -> {
            int x = GRID_START_X + (sun.getPosition().getX() * TILE_WIDTH);
            int y = GRID_START_Y + (sun.getPosition().getY() * TILE_HEIGHT);
            sunRenderer.render(graphics, sun, x, y);
        });
    }
}