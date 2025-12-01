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
}
