package com.ldts.pvs.view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class SpriteImageLoader {
    private final Map<String, BufferedImage> spriteCache;

    public SpriteImageLoader() {
        this.spriteCache = new HashMap<>();
    }

    public BufferedImage loadSprite(String path) {
        if (spriteCache.containsKey(path)) {
            return spriteCache.get(path);
        }

        try {
            InputStream stream = getClass().getClassLoader().getResourceAsStream(path);
            if (stream == null) {
                System.err.println("Sprite not found: " + path);
                return null;
            }

            BufferedImage originalImage = ImageIO.read(stream);

            // Flip zombie sprites horizontally so they face left
            boolean isZombie = path.contains("zombies/");
            if (isZombie) {
                originalImage = flipHorizontally(originalImage);
            }

            // Determine target size based on sprite type
            int targetSize;
            boolean isPlantOrZombie = path.contains("plants/") || path.contains("zombies/");
            boolean isProjectileOrSun = path.contains("projectiles/") || path.contains("sprites/sun.png")
                    || path.contains("lawnMower");

            if (isPlantOrZombie) {
                targetSize = 16; // Plants and zombies: 16x16
            } else if (isProjectileOrSun) {
                targetSize = 8; // Projectiles, suns, lawnmowers: 8x8
            } else {
                targetSize = 16; // Default to 16x16
            }

            // Scale if needed
            BufferedImage scaledImage;
            if (originalImage.getWidth() == targetSize && originalImage.getHeight() == targetSize) {
                scaledImage = originalImage; // No scaling needed
            } else {
                scaledImage = new BufferedImage(targetSize, targetSize, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = scaledImage.createGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.drawImage(originalImage, 0, 0, targetSize, targetSize, null);
                g2d.dispose();
            }

            spriteCache.put(path, scaledImage);
            return scaledImage;
        } catch (IOException e) {
            System.err.println("Error loading sprite: " + path);
            e.printStackTrace();
            return null;
        }
    }

    private BufferedImage flipHorizontally(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        BufferedImage flipped = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = flipped.createGraphics();
        g.drawImage(image, width, 0, -width, height, null);
        g.dispose();
        return flipped;
    }

    public void drawSprite(TextGraphics graphics, BufferedImage sprite, int screenX, int screenY) {
        if (sprite == null)
            return;

        int width = sprite.getWidth();
        int height = sprite.getHeight();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int a = sprite.getRGB(x, y);

                // Extract alpha and RGB components
                int alpha = (a >> 24) & 0xff;
                int red = (a >> 16) & 255;
                int green = (a >> 8) & 255;
                int blue = a & 255;

                // Skip transparent pixels
                if (alpha == 0)
                    continue;

                // Create solid color pixel using space character with colored background
                TextColor color = new TextColor.RGB(red, green, blue);
                com.googlecode.lanterna.TextCharacter c = new com.googlecode.lanterna.TextCharacter(
                        ' ',
                        color, // foreground
                        color // background (same as foreground for solid pixel)
                );

                graphics.setCharacter(screenX + x, screenY + y, c);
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