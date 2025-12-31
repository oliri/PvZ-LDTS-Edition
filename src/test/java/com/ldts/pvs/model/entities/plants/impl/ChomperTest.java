package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.impl.BasicZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ChomperTest {
    private Chomper chomper;
    private Position position;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        position = new Position(5, 2);
        chomper = new Chomper(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(100, chomper.getHealth());
    }

    @Test
    void testCost() {
        assertEquals(150, chomper.getCost());
    }

    @Test
    void testCooldown() {
        assertEquals(30000, chomper.getCooldown());
    }

    @Test
    void testSetLane() {
        chomper.setLane(lane);
        assertNotNull(lane);
    }

    @Test
    void testUpdateWithNoZombies() {
        when(lane.getZombies()).thenReturn(new ArrayList<>());
        chomper.setLane(lane);

        chomper.update(100);

        // Should not eat anything
        verify(lane).getZombies();
    }

    @Test
    void testEatAdjacentZombie() {
        BasicZombie zombie = new BasicZombie(new Position(5, 2)); // Same position
        List<com.ldts.pvs.model.entities.zombies.Zombie> zombies = new ArrayList<>();
        zombies.add(zombie);

        when(lane.getZombies()).thenReturn(zombies);
        chomper.setLane(lane);

        assertFalse(zombie.isDead());
        chomper.update(100);
        assertTrue(zombie.isDead()); // Chomper ate the zombie
    }
}
