package com.ldts.pvs.view.renderers;

import com.ldts.pvs.model.entities.GameEntity;
import com.ldts.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public abstract class EntityRenderer<T extends GameEntity> {
    protected final SpriteImageLoader spriteLoader;
    protected final boolean useSprites;

    public EntityRenderer(SpriteImageLoader spriteLoader) {
        this.spriteLoader = spriteLoader;
        this.useSprites = true; // Set to false to use placeholders only
    }

    public void render(TextGraphics graphics, T entity, int screenX, int screenY) {
        BufferedImage sprite = null;
        if (useSprites) {
            sprite = loadSprite(entity);
        }

        if (sprite != null) {
            // Bottom-align sprites: taller sprites should align with ground
            int spriteHeight = sprite.getHeight();
            int adjustedY = screenY + 16 - spriteHeight; // 16 = TILE_HEIGHT

            spriteLoader.drawSprite(graphics, sprite, screenX, adjustedY);
        } else {
            // Fallback to placeholder at bottom of tile
            renderPlaceholder(graphics, entity, screenX, screenY + 16 - 8); // Placeholder at bottom
        }
    }

    protected abstract BufferedImage loadSprite(T entity);

    protected abstract void renderPlaceholder(TextGraphics graphics, T entity, int x, int y);

    protected void drawPlaceholder(TextGraphics graphics, int x, int y, String symbol, String colorName) {
        graphics.setForegroundColor(parseColor(colorName));
        graphics.putString(x, y, symbol);
    }

    private TextColor parseColor(String color) {
        switch (color.toLowerCase()) {
            case "white":
                return TextColor.ANSI.WHITE;
            case "black":
                return TextColor.ANSI.BLACK;
            case "red":
                return TextColor.ANSI.RED;
            case "green":
                return TextColor.ANSI.GREEN;
            case "blue":
                return TextColor.ANSI.BLUE;
            case "yellow":
                return TextColor.ANSI.YELLOW;
            case "cyan":
                return TextColor.ANSI.CYAN;
            case "magenta":
                return TextColor.ANSI.MAGENTA;
            default:
                return TextColor.ANSI.WHITE;
        }
    }
}
