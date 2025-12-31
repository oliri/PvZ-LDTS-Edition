package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Chomper;
import com.ldts.pvs.model.entities.zombies.impl.BasicZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShortRangedPlantTest {
    private Chomper plant;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        plant = new Chomper(new Position(5, 2));
    }

    @Test
    void testSetLane() {
        plant.setLane(lane);
    }

    @Test
    void testUpdateWithNoZombies() {
        when(lane.getZombies()).thenReturn(new ArrayList<>());
        plant.setLane(lane);
        plant.update(100);
    }

    @Test
    void testUpdateWithZombie() {
        BasicZombie zombie = new BasicZombie(new Position(5, 2));
        List zombies = new ArrayList<>();
        zombies.add(zombie);
        when(lane.getZombies()).thenReturn(zombies);
        plant.setLane(lane);
        plant.update(100);
    }

    @Test
    void testGetCost() {
        assertEquals(150, plant.getCost());
    }
}
