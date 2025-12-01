package com.ldts.pvs.view.renderers;

import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.projectiles.impl.*;
import com.ldts.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public class ProjectileRenderer extends EntityRenderer<Projectile> {

    public ProjectileRenderer(SpriteImageLoader spriteLoader) {
        super(spriteLoader);
    }

    @Override
    protected BufferedImage loadSprite(Projectile projectile) {
        String spritePath = getSpritePath(projectile);
        return spriteLoader.loadSprite(spritePath);
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, Projectile projectile, int x, int y) {
        String symbol = getProjectileSymbol(projectile);
        String color = getProjectileColor(projectile);
        drawPlaceholder(graphics, x, y, symbol, color);
    }

    private String getSpritePath(Projectile projectile) {
        String spriteName;
        if (projectile instanceof Pea)
            spriteName = "pea";
        else if (projectile instanceof FrozenPea)
            spriteName = "frozenPea";
        else if (projectile instanceof FirePea)
            spriteName = "firePea";
        else
            spriteName = "pea";

        return "sprites/projectiles/" + spriteName + ".png";
    }

    private String getProjectileSymbol(Projectile projectile) {
        if (projectile instanceof FrozenPea)
            return "❄";
        if (projectile instanceof FirePea)
            return "🔥";
        return "•"; // Normal pea
    }

    private String getProjectileColor(Projectile projectile) {
        if (projectile instanceof FrozenPea)
            return "cyan";
        if (projectile instanceof FirePea)
            return "red";
        return "green"; // Normal pea
    }
}
