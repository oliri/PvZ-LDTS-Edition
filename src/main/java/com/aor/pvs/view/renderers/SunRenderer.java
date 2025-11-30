package com.aor.pvs.view.renderers;

import com.aor.pvs.model.arena.Sun;
import com.aor.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public class SunRenderer extends EntityRenderer<Sun> {

    public SunRenderer(SpriteImageLoader spriteLoader) {
        super(spriteLoader);
    }

    @Override
    protected BufferedImage loadSprite(Sun sun) {
        return spriteLoader.loadSprite("sprites/ui/sun.png");
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, Sun sun, int x, int y) {
        drawPlaceholder(graphics, x, y, "☀", "yellow");
    }
}
