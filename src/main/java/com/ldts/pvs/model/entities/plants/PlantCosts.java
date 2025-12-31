package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.entities.plants.impl.*;

public class PlantCosts {
    public static int getCost(Class<? extends Plant> plantClass) {
        if (plantClass == Sunflower.class)
            return 50;
        if (plantClass == TwinSunflower.class)
            return 150;
        if (plantClass == Peashooter.class)
            return 100;
        if (plantClass == Repeater.class)
            return 200;
        if (plantClass == SnowPea.class)
            return 175;
        if (plantClass == WallNut.class)
            return 50;
        if (plantClass == TallNut.class)
            return 125;
        if (plantClass == Chomper.class)
            return 150;
        if (plantClass == Torchwood.class)
            return 175;
        if (plantClass == PotatoMine.class)
            return 25;
        return 0;
    }
}
