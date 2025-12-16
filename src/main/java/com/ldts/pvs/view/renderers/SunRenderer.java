package com.ldts.pvs.view.renderers;

import com.ldts.pvs.model.arena.Sun;
import com.ldts.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public class SunRenderer extends EntityRenderer<Sun> {

    public SunRenderer(SpriteImageLoader spriteLoader) {
        super(spriteLoader);
    }

    @Override
    protected BufferedImage loadSprite(Sun sun) {
        return spriteLoader.loadSprite("com/ldts/pvs/resources/sprites/sun.png");
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, Sun sun, int x, int y) {
        drawPlaceholder(graphics, x, y, "☀", "yellow");
    }
}
