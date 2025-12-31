package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Peashooter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class RangedPlantTest {
    private Peashooter plant;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        plant = new Peashooter(new Position(5, 2));
    }

    @Test
    void testGetAttackDamage() {
        assertEquals(20, plant.getAttackDamage());
    }

    @Test
    void testGetFireRate() {
        assertEquals(1500, plant.getFireRate());
    }

    @Test
    void testCanShoot() {
        long time = System.currentTimeMillis() + 2000;
        plant.setLane(lane);
        assertTrue(plant.canShoot(time));
    }

    @Test
    void testShoot() {
        long time = System.currentTimeMillis();
        plant.shoot(time);
    }

    @Test
    void testSetLane() {
        plant.setLane(lane);
    }

    @Test
    void testUpdate() {
        plant.setLane(lane);
        plant.update(100);
    }
}
