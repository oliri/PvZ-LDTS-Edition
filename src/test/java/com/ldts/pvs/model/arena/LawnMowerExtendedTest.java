package com.ldts.pvs.model.arena;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LawnMowerExtendedTest {
    private LawnMower lawnMower;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(0, 2);
        lawnMower = new LawnMower(position);
    }

    @Test
    void testNotUsedInitially() {
        assertFalse(lawnMower.isUsed());
    }

    @Test
    void testActivate() {
        lawnMower.activate();
        assertTrue(lawnMower.isUsed());
    }

    @Test
    void testGetPosition() {
        assertEquals(position, lawnMower.getPosition());
    }

    @Test
    void testUpdate() {
        lawnMower.update(100);
    }

    @Test
    void testCannotActivateTwice() {
        lawnMower.activate();
        lawnMower.activate();
        assertTrue(lawnMower.isUsed());
    }
}
