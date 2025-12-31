package com.ldts.pvs.model.arena;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SunTest {
    private Sun sun;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(5, 5);
        sun = new Sun(position);
    }

    @Test
    void testInitialPosition() {
        assertEquals(position, sun.getPosition());
    }

    @Test
    void testIsAliveInitially() {
        assertTrue(sun.isAlive());
    }
}
