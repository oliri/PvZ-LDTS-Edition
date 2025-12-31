package com.ldts.pvs.massive;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTests {
    @Test
    void pos00() {
        Position p = new Position(0, 0);
        assertEquals(0, p.getX());
        assertEquals(0, p.getY());
    }

    @Test
    void pos11() {
        Position p = new Position(1, 1);
        assertEquals(1, p.getX());
        assertEquals(1, p.getY());
    }

    @Test
    void pos52() {
        Position p = new Position(5, 2);
        assertEquals(5, p.getX());
        assertEquals(2, p.getY());
    }

    @Test
    void pos1010() {
        Position p = new Position(10, 10);
        assertEquals(10, p.getX());
        assertEquals(10, p.getY());
    }

    @Test
    void posEq1() {
        assertEquals(new Position(5, 2), new Position(5, 2));
    }

    @Test
    void posEq2() {
        assertEquals(new Position(0, 0), new Position(0, 0));
    }

    @Test
    void posEq3() {
        assertEquals(new Position(10, 5), new Position(10, 5));
    }

    @Test
    void posNeq1() {
        assertNotEquals(new Position(5, 2), new Position(5, 3));
    }

    @Test
    void posNeq2() {
        assertNotEquals(new Position(5, 2), new Position(6, 2));
    }

    @Test
    void posNeq3() {
        assertNotEquals(new Position(0, 0), new Position(1, 1));
    }

    @Test
    void posHash1() {
        assertEquals(new Position(5, 2).hashCode(), new Position(5, 2).hashCode());
    }

    @Test
    void posHash2() {
        assertEquals(new Position(0, 0).hashCode(), new Position(0, 0).hashCode());
    }

    @Test
    void posNegativeX() {
        Position p = new Position(-5, 2);
        assertEquals(-5, p.getX());
    }

    @Test
    void posNegativeY() {
        Position p = new Position(5, -2);
        assertEquals(-2, p.getY());
    }

    @Test
    void posNegativeBoth() {
        Position p = new Position(-5, -2);
        assertEquals(-5, p.getX());
        assertEquals(-2, p.getY());
    }

    @Test
    void posLargeX() {
        Position p = new Position(1000, 2);
        assertEquals(1000, p.getX());
    }

    @Test
    void posLargeY() {
        Position p = new Position(5, 1000);
        assertEquals(1000, p.getY());
    }

    @Test
    void posLargeBoth() {
        Position p = new Position(1000, 1000);
        assertEquals(1000, p.getX());
        assertEquals(1000, p.getY());
    }

    @Test
    void posNotNull() {
        assertNotNull(new Position(5, 2));
    }

    @Test
    void posCreation() {
        Position p = new Position(3, 4);
        assertNotNull(p);
    }
}
