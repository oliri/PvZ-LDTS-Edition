package com.ldts.pvs.view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class SpriteImageLoader {
    private final Map<String, BufferedImage> spriteCache;
    private static final char PIXEL_CHAR = '█';

    public SpriteImageLoader() {
        this.spriteCache = new HashMap<>();
    }

    public BufferedImage loadSprite(String path) {
        if (spriteCache.containsKey(path)) {
            return spriteCache.get(path);
        }

        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream(path);
            if (is == null) {
                System.err.println("Sprite not found: " + path);
                return createPlaceholder(32, 32);
            }

            BufferedImage image = ImageIO.read(is);
            spriteCache.put(path, image);
            return image;

        } catch (IOException e) {
            System.err.println("Error loading sprite: " + path);
            return createPlaceholder(32, 32);
        }
    }

    public void drawSprite(TextGraphics graphics, BufferedImage sprite, int screenX, int screenY) {
        if (sprite == null) return;

        int width = sprite.getWidth();
        int height = sprite.getHeight();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = sprite.getRGB(x, y);
                
                // Skip transparent pixels
                int alpha = (rgb >> 24) & 0xFF;
                if (alpha < 128) continue;

                // Extract RGB components
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                // Set color and draw pixel
                graphics.setForegroundColor(new TextColor.RGB(r, g, b));
                graphics.putString(screenX + x, screenY + y, String.valueOf(PIXEL_CHAR));
            }
        }
    }

    private BufferedImage createPlaceholder(int width, int height) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        
        // Create simple colored square as placeholder
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) {
                    img.setRGB(x, y, Color.WHITE.getRGB());
                } else {
                    img.setRGB(x, y, Color.GRAY.getRGB());
                }
            }
        }
        
        return img;
    }

    public void clearCache() {
        spriteCache.clear();
    }
}
