package com.ldts.pvs.model.arena;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArenaTest {
    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena(9, 5, 5); // width, height, numLanes
    }

    @Test
    void testArenaInitialization() {
        assertEquals(9, arena.getWidth());
        assertEquals(5, arena.getNumLanes());
    }

    @Test
    void testGetLane() {
        assertNotNull(arena.getLane(0));
        assertNotNull(arena.getLane(4));
    }

    @Test
    void testEachLaneHasLawnMower() {
        for (int i = 0; i < arena.getNumLanes(); i++) {
            Lane lane = arena.getLane(i);
            assertNotNull(lane.getLawnMower());
            assertFalse(lane.getLawnMower().isUsed());
        }
    }

    @Test
    void testCanPlacePlantInBounds() {
        Position pos = new Position(3, 2);
        assertTrue(arena.canPlacePlant(pos));
    }

    @Test
    void testCannotPlacePlantOutOfBounds() {
        assertFalse(arena.canPlacePlant(new Position(-1, 2)));
        assertFalse(arena.canPlacePlant(new Position(10, 2)));
        assertFalse(arena.canPlacePlant(new Position(3, -1)));
        assertFalse(arena.canPlacePlant(new Position(3, 10)));
    }

    @Test
    void testAddSun() {
        Sun sun = new Sun(new Position(5, 2));
        arena.addSun(sun);
        assertEquals(1, arena.getSuns().size());
    }

    @Test
    void testRemoveSun() {
        Sun sun = new Sun(new Position(5, 2));
        arena.addSun(sun);
        arena.removeSun(sun);
        assertEquals(0, arena.getSuns().size());
    }

    @Test
    void testGetAllLanes() {
        assertEquals(5, arena.getLanes().size());
    }

    @Test
    void testSpawnZombie() {
        com.ldts.pvs.model.entities.zombies.impl.BasicZombie zombie = new com.ldts.pvs.model.entities.zombies.impl.BasicZombie(
                new Position(11, 2));
        arena.getLane(2).addZombie(zombie);
        assertEquals(1, arena.getLane(2).getZombies().size());
    }

    @Test
    void testGetWidth() {
        assertEquals(9, arena.getWidth());
    }

    @Test
    void testGetHeight() {
        assertEquals(arena.getNumLanes(), 5);
    }

    @Test
    void testMultipleSunsManagement() {
        Sun sun1 = new Sun(new Position(2, 1));
        Sun sun2 = new Sun(new Position(5, 3));
        arena.addSun(sun1);
        arena.addSun(sun2);
        assertEquals(2, arena.getSuns().size());
    }
}
