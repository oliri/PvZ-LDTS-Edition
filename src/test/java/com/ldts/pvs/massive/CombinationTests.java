package com.ldts.pvs.massive;

import org.junit.jupiter.api.Test;
import com.ldts.pvs.model.arena.*;
import com.ldts.pvs.model.entities.plants.impl.*;
import com.ldts.pvs.model.entities.zombies.impl.*;
import static org.junit.jupiter.api.Assertions.*;

class CombinationTests {
    @Test
    void combo1_SunflowerAndPeashooter() {
        new Sunflower(new Position(2, 1));
        new Peashooter(new Position(3, 1));
    }

    @Test
    void combo2_WallNutAndPeashooter() {
        new WallNut(new Position(5, 2));
        new Peashooter(new Position(3, 2));
    }

    @Test
    void combo3_RepeaterAndTorchwood() {
        new Repeater(new Position(3, 2));
        new Torchwood(new Position(6, 2));
    }

    @Test
    void combo4_SnowPeaAndWallNut() {
        new SnowPea(new Position(3, 2));
        new WallNut(new Position(5, 2));
    }

    @Test
    void combo5_ChomperAndTallNut() {
        new Chomper(new Position(5, 2));
        new TallNut(new Position(6, 2));
    }

    @Test
    void combo6_AllDefense() {
        new WallNut(new Position(5, 1));
        new TallNut(new Position(5, 2));
    }

    @Test
    void combo7_AllOffense() {
        new Peashooter(new Position(3, 1));
        new Repeater(new Position(3, 2));
        new SnowPea(new Position(3, 3));
    }

    @Test
    void combo8_AllSun() {
        new Sunflower(new Position(2, 1));
        new TwinSunflower(new Position(2, 2));
    }

    @Test
    void combo9_BasicAndCone() {
        new BasicZombie(new Position(10, 1));
        new ConeheadZombie(new Position(10, 2));
    }

    @Test
    void combo10_AllZombieTypes() {
        new BasicZombie(new Position(10, 1));
        new ConeheadZombie(new Position(10, 2));
        new BucketZombie(new Position(10, 3));
    }

    @Test
    void combo11_PeaVariants() {
        new com.ldts.pvs.model.entities.projectiles.impl.Pea(new Position(5, 1));
        new com.ldts.pvs.model.entities.projectiles.impl.FrozenPea(new Position(5, 2));
        new com.ldts.pvs.model.entities.projectiles.impl.FirePea(new Position(5, 3));
    }

    @Test
    void combo12_LaneWithEverything() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Sunflower(new Position(2, 0)));
        l.addPlant(new Peashooter(new Position(3, 0)));
        l.addZombie(new BasicZombie(new Position(10, 0)));
        l.addProjectile(new com.ldts.pvs.model.entities.projectiles.impl.Pea(new Position(5, 0)));
    }

    @Test
    void combo13_ArenaFullSetup() {
        Arena a = new Arena(12, 5, 5);
        for (int i = 0; i < 5; i++) {
            a.getLane(i).addPlant(new Sunflower(new Position(2, i)));
        }
    }

    @Test
    void combo14_MultiLaneBattle() {
        Arena a = new Arena(12, 5, 5);
        a.getLane(0).addPlant(new Peashooter(new Position(3, 0)));
        a.getLane(0).addZombie(new BasicZombie(new Position(10, 0)));
        a.getLane(1).addPlant(new SnowPea(new Position(3, 1)));
        a.getLane(1).addZombie(new ConeheadZombie(new Position(10, 1)));
    }

    @Test
    void combo15_DefensiveFormation() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new WallNut(new Position(4, 0)));
        l.addPlant(new TallNut(new Position(5, 0)));
        l.addPlant(new WallNut(new Position(6, 0)));
    }

    @Test
    void combo16_OffensiveFormation() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Peashooter(new Position(2, 0)));
        l.addPlant(new Peashooter(new Position(3, 0)));
        l.addPlant(new Repeater(new Position(4, 0)));
    }

    @Test
    void combo17_SupportFormation() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Sunflower(new Position(1, 0)));
        l.addPlant(new Sunflower(new Position(2, 0)));
        l.addPlant(new TwinSunflower(new Position(3, 0)));
    }
}
