package com.ldts.pvs.model.arena;

import com.ldts.pvs.model.entities.plants.impl.Peashooter;
import com.ldts.pvs.model.entities.zombies.impl.BasicZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LaneTest {
    private Lane lane;

    @BeforeEach
    void setUp() {
        Position lawnMowerPos = new Position(0, 0);
        lane = new Lane(0, lawnMowerPos);
    }

    @Test
    void testLaneInitialization() {
        assertTrue(lane.getPlants().isEmpty());
        assertTrue(lane.getZombies().isEmpty());
        assertNotNull(lane.getLawnMower());
    }

    @Test
    void testAddPlant() {
        Position pos = new Position(3, 0);
        Peashooter plant = new Peashooter(pos);

        lane.addPlant(plant);

        assertEquals(1, lane.getPlants().size());
        assertEquals(plant, lane.getPlantAt(pos));
    }

    @Test
    void testAddZombie() {
        Position pos = new Position(8, 0);
        BasicZombie zombie = new BasicZombie(pos);

        lane.addZombie(zombie);

        assertEquals(1, lane.getZombies().size());
    }

    @Test
    void testRemovePlant() {
        Position pos = new Position(3, 0);
        Peashooter plant = new Peashooter(pos);

        lane.addPlant(plant);
        lane.removePlant(plant);

        assertEquals(0, lane.getPlants().size());
    }

    @Test
    void testAddProjectile() {
        lane.addProjectile(new com.ldts.pvs.model.entities.projectiles.impl.Pea(new Position(5, 0)));
        assertEquals(1, lane.getProjectiles().size());
    }

    @Test
    void testRemoveZombie() {
        BasicZombie zombie = new BasicZombie(new Position(8, 0));
        lane.addZombie(zombie);
        lane.removeZombie(zombie);
        assertEquals(0, lane.getZombies().size());
    }

    @Test
    void testGetPlantAtPosition() {
        Position pos = new Position(4, 0);
        Peashooter plant = new Peashooter(pos);
        lane.addPlant(plant);
        assertNotNull(lane.getPlantAt(pos));
    }

    @Test
    void testCollisionDetection() {
        Peashooter plant = new Peashooter(new Position(5, 0));
        BasicZombie zombie = new BasicZombie(new Position(5, 0));
        lane.addPlant(plant);
        lane.addZombie(zombie);
    }

    @Test
    void testProjectileHitsZombie() {
        com.ldts.pvs.model.entities.projectiles.impl.Pea pea = new com.ldts.pvs.model.entities.projectiles.impl.Pea(
                new Position(7, 0));
        BasicZombie zombie = new BasicZombie(new Position(7, 0));
        lane.addProjectile(pea);
        lane.addZombie(zombie);
    }

    @Test
    void testRemoveProjectile() {
        com.ldts.pvs.model.entities.projectiles.impl.Pea pea = new com.ldts.pvs.model.entities.projectiles.impl.Pea(
                new Position(6, 0));
        lane.addProjectile(pea);
        lane.removeProjectile(pea);
        assertEquals(0, lane.getProjectiles().size());
    }

    @Test
    void testGetLawnMower() {
        assertNotNull(lane.getLawnMower());
    }

    @Test
    void testLawnMowerActivation() {
        assertFalse(lane.getLawnMower().isUsed());
    }

    @Test
    void testMultiplePlantsInLane() {
        Peashooter p1 = new Peashooter(new Position(2, 0));
        Peashooter p2 = new Peashooter(new Position(4, 0));
        lane.addPlant(p1);
        lane.addPlant(p2);
        assertEquals(2, lane.getPlants().size());
    }

    @Test
    void testMultipleZombiesInLane() {
        BasicZombie z1 = new BasicZombie(new Position(10, 0));
        BasicZombie z2 = new BasicZombie(new Position(11, 0));
        lane.addZombie(z1);
        lane.addZombie(z2);
        assertEquals(2, lane.getZombies().size());
    }
}
