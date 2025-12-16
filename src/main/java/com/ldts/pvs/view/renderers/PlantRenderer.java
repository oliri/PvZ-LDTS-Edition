package com.ldts.pvs.view.renderers;

import com.ldts.pvs.model.entities.plants.Plant;
import com.ldts.pvs.model.entities.plants.impl.*;
import com.ldts.pvs.view.SpriteImageLoader;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.awt.image.BufferedImage;

public class PlantRenderer extends EntityRenderer<Plant> {

    public PlantRenderer(SpriteImageLoader spriteLoader) {
        super(spriteLoader);
    }

    @Override
    protected BufferedImage loadSprite(Plant plant) {
        String spritePath = getSpritePath(plant);
        return spriteLoader.loadSprite(spritePath);
    }

    @Override
    protected void renderPlaceholder(TextGraphics graphics, Plant plant, int x, int y) {
        String symbol = getPlantSymbol(plant);
        String color = getPlantColor(plant);
        drawPlaceholder(graphics, x, y, symbol, color);
    }

    private String getSpritePath(Plant plant) {
        String spriteName;
        if (plant instanceof Sunflower)
            spriteName = "sunflower";
        else if (plant instanceof TwinSunflower)
            spriteName = "twinSunflower";
        else if (plant instanceof Peashooter)
            spriteName = "peashooter";
        else if (plant instanceof Repeater)
            spriteName = "repeater";
        else if (plant instanceof SnowPea)
            spriteName = "snowPea";
        else if (plant instanceof WallNut)
            spriteName = "wallNut";
        else if (plant instanceof TallNut)
            spriteName = "tallNut";
        else if (plant instanceof Chomper)
            spriteName = "chomper";
        else if (plant instanceof Torchwood)
            spriteName = "torchwood";
        else if (plant instanceof PotatoMine)
            spriteName = "potatoMine";
        else
            spriteName = "peashooter";

        return "com/ldts/pvs/resources/sprites/plants/" + spriteName + ".png";
    }

    private String getPlantSymbol(Plant plant) {
        if (plant instanceof Sunflower)
            return "S";
        if (plant instanceof TwinSunflower)
            return "$";
        if (plant instanceof Peashooter)
            return "P";
        if (plant instanceof Repeater)
            return "R";
        if (plant instanceof SnowPea)
            return "I";
        if (plant instanceof WallNut)
            return "W";
        if (plant instanceof TallNut)
            return "T";
        if (plant instanceof Chomper)
            return "C";
        if (plant instanceof Torchwood)
            return "#";
        if (plant instanceof PotatoMine)
            return "M";
        return "P";
    }

    private String getPlantColor(Plant plant) {
        if (plant instanceof Sunflower || plant instanceof TwinSunflower)
            return "yellow";
        if (plant instanceof SnowPea)
            return "cyan";
        if (plant instanceof Torchwood)
            return "red";
        if (plant instanceof WallNut || plant instanceof TallNut)
            return "white";
        return "green"; // Default plant color
    }
}
