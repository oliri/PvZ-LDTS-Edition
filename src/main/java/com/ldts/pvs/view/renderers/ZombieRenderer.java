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
        String spritePath = getSpritePath(zombie);
        return spriteLoader.loadSprite(spritePath);
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, Zombie zombie, int x, int y) {
        String symbol = "█";
        String color = getZombieColor(zombie);
        drawPlaceholder(graphics, x, y, symbol, color);
    }

    private String getSpritePath(Zombie zombie) {
        String spriteName;
        if (zombie instanceof Gargantuar)
            spriteName = "Gargantuar";
        else if (zombie instanceof BucketZombie)
            spriteName = "BucketZombie";
        else if (zombie instanceof ConeheadZombie)
            spriteName = "ConeZombie";
        else if (zombie instanceof FootballZombie)
            spriteName = "FootballZombie";
        else if (zombie instanceof NewspaperZombie)
            spriteName = "NewspaperZombie";
        else if (zombie instanceof DancingZombie)
            spriteName = "DancingZombie";
        else
            spriteName = "zombie";

        return "com/ldts/pvs/resources/sprites/zombies/" + spriteName + ".png";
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
        if (zombie instanceof NewspaperZombie)
            return "white";
        if (zombie instanceof DancingZombie)
            return "magenta";
        return "green"; // BasicZombie
    }
}
