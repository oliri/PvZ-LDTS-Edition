package com.ldts.pvs.view.renderers;

import com.ldts.pvs.model.entities.zombies.Zombie;
import com.ldts.pvs.model.entities.zombies.impl.*;
import com.ldts.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public class ZombieRenderer extends EntityRenderer<Zombie> {

    public ZombieRenderer(SpriteImageLoader spriteLoader) {
        super(spriteLoader);
    }

    @Override
    protected BufferedImage loadSprite(Zombie zombie) {
        // Use zombie.png for all zombie types
        return spriteLoader.loadSprite("com/ldts/pvs/resources/sprites/zombies/zombie.png");
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, Zombie zombie, int x, int y) {
        String symbol = "█"; // Filled block instead of 'Z'
        String color = getZombieColor(zombie);
        drawPlaceholder(graphics, x, y, symbol, color);
    }

    private String getSpritePath(Zombie zombie) {
        // All zombies use the same placeholder sprite
        return "com/ldts/pvs/resources/sprites/zombies/zombie.png";
    }

    private String getZombieColor(Zombie zombie) {
        if (zombie instanceof Gargantuar)
            return "red";
        if (zombie instanceof BucketZombie)
            return "cyan";
        if (zombie instanceof ConeheadZombie)
            return "yellow";
        if (zombie instanceof FootballZombie)
            return "magenta";
        return "green"; // Basic zombie color
    }
}
