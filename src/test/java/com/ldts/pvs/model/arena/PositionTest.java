package com.ldts.pvs.model.arena;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testConstructor() {
        Position pos = new Position(5, 3);
        assertEquals(5, pos.getX());
        assertEquals(3, pos.getY());
    }

    @Test
    void testEquals() {
        Position pos1 = new Position(2, 4);
        Position pos2 = new Position(2, 4);
        Position pos3 = new Position(3, 4);

        assertEquals(pos1, pos2);
        assertNotEquals(pos1, pos3);
    }

    @Test
    void testHashCode() {
        Position pos1 = new Position(1, 1);
        Position pos2 = new Position(1, 1);

        assertEquals(pos1.hashCode(), pos2.hashCode());
    }
}
