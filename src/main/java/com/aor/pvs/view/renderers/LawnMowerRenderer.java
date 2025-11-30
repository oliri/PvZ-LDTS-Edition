package com.aor.pvs.view.renderers;

import com.aor.pvs.model.arena.LawnMower;
import com.aor.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public class LawnMowerRenderer extends EntityRenderer<LawnMower> {

    public LawnMowerRenderer(SpriteImageLoader spriteLoader) {
        super(spriteLoader);
    }

    @Override
    protected BufferedImage loadSprite(LawnMower lawnMower) {
        return spriteLoader.loadSprite("sprites/ui/lawnMower.png");
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, LawnMower lawnMower, int x, int y) {
        if (lawnMower.isUsed()) {
            return; // Don't render used lawnmowers
        }
        drawPlaceholder(graphics, x, y, "🚜", "white");
    }
}
