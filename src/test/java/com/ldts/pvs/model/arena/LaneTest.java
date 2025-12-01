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
}
