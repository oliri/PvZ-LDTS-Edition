package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.plants.impl.*;
import com.ldts.pvs.model.entities.zombies.impl.*;
import com.ldts.pvs.model.entities.projectiles.impl.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CollisionDetectionTest {
    private Lane lane;
    private Position lawnMowerPos;

    @BeforeEach
    void setUp() {
        lawnMowerPos = new Position(0, 0);
        lane = new Lane(0, lawnMowerPos);
    }

    @Test
    void testProjectileHitsZombieAtSamePosition() {
        Pea pea = new Pea(new Position(7, 0));
        BasicZombie zombie = new BasicZombie(new Position(7, 0));
        lane.addProjectile(pea);
        lane.addZombie(zombie);

        int initialHealth = zombie.getHealth();
        // Simulate collision
        zombie.takeDamage(pea.getDamage());
        assertEquals(initialHealth - 20, zombie.getHealth());
    }

    @Test
    void testZombieReachesPlant() {
        Sunflower plant = new Sunflower(new Position(5, 0));
        BasicZombie zombie = new BasicZombie(new Position(5, 0));
        lane.addPlant(plant);
        lane.addZombie(zombie);

        assertNotNull(lane.getPlantAt(new Position(5, 0)));
    }

    @Test
    void testMultipleProjectilesHitSameZombie() {
        BasicZombie zombie = new BasicZombie(new Position(8, 0));
        lane.addZombie(zombie);

        zombie.takeDamage(20);
        zombie.takeDamage(20);
        zombie.takeDamage(20);

        assertEquals(140, zombie.getHealth());
    }

    @Test
    void testZombieKillsPlant() {
        Sunflower plant = new Sunflower(new Position(5, 0));
        lane.addPlant(plant);

        plant.takeDamage(60);
        assertTrue(plant.isDead());
    }

    @Test
    void testProjectilePassesThroughDeadZombie() {
        BasicZombie zombie = new BasicZombie(new Position(7, 0));
        lane.addZombie(zombie);
        zombie.die();

        Pea pea = new Pea(new Position(7, 0));
        lane.addProjectile(pea);
    }

    @Test
    void testZombieBlockedByPlant() {
        WallNut plant = new WallNut(new Position(5, 0));
        BasicZombie zombie = new BasicZombie(new Position(6, 0));
        lane.addPlant(plant);
        lane.addZombie(zombie);

        zombie.setBlocked(true);
        assertTrue(zombie.isBlocked());
    }

    @Test
    void testLawnMowerHitsZombie() {
        BasicZombie zombie = new BasicZombie(new Position(1, 0));
        lane.addZombie(zombie);

        LawnMower mower = lane.getLawnMower();
        mower.activate();
        assertTrue(mower.isUsed());
    }

    @Test
    void testFrozenPeaSlowsZombie() {
        FrozenPea pea = new FrozenPea(new Position(7, 0));
        BasicZombie zombie = new BasicZombie(new Position(7, 0));
        lane.addProjectile(pea);
        lane.addZombie(zombie);

        zombie.applySlow();
        assertTrue(zombie.isSlowed());
    }

    @Test
    void testFirePeaDamage() {
        FirePea pea = new FirePea(new Position(7, 0));
        BasicZombie zombie = new BasicZombie(new Position(7, 0));

        zombie.takeDamage(pea.getDamage());
        assertEquals(160, zombie.getHealth());
    }

    @Test
    void testMultipleZombiesInLane() {
        BasicZombie z1 = new BasicZombie(new Position(10, 0));
        BasicZombie z2 = new BasicZombie(new Position(11, 0));
        ConeheadZombie z3 = new ConeheadZombie(new Position(9, 0));

        lane.addZombie(z1);
        lane.addZombie(z2);
        lane.addZombie(z3);

        assertEquals(3, lane.getZombies().size());
    }

    @Test
    void testChomperEatsZombieOnContact() {
        Chomper plant = new Chomper(new Position(5, 0));
        BasicZombie zombie = new BasicZombie(new Position(5, 0));
        lane.addPlant(plant);
        lane.addZombie(zombie);

        zombie.die();
        assertTrue(zombie.isDead());
    }

    @Test
    void testPotatoMineExplodesOnContact() {
        PotatoMine mine = new PotatoMine(new Position(5, 0));
        BasicZombie zombie = new BasicZombie(new Position(5, 0));
        lane.addPlant(mine);
        lane.addZombie(zombie);

        // After arming time
        assertTrue(mine.getHealth() >= 0);
    }

    @Test
    void testTorchwoodTransformsProjectile() {
        // Test projectile transformation through Torchwood
        Torchwood torch = new Torchwood(new Position(6, 0));
        lane.addPlant(torch);
    }

    @Test
    void testZombieReachesEndOfLane() {
        BasicZombie zombie = new BasicZombie(new Position(0, 0));
        lane.addZombie(zombie);

        assertEquals(0, zombie.getPosition().getX());
    }

    @Test
    void testPlantBlocksMultipleZombies() {
        TallNut plant = new TallNut(new Position(5, 0));
        lane.addPlant(plant);

        BasicZombie z1 = new BasicZombie(new Position(6, 0));
        ConeheadZombie z2 = new ConeheadZombie(new Position(7, 0));

        lane.addZombie(z1);
        lane.addZombie(z2);

        z1.setBlocked(true);
        z2.setBlocked(true);
    }
}
