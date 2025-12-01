package com.ldts.pvs.model.arena;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LawnMowerTest {
    private LawnMower lawnMower;

    @BeforeEach
    void setUp() {
        lawnMower = new LawnMower(new Position(0, 2));
    }

    @Test
    void testLawnMowerInitialization() {
        assertFalse(lawnMower.isUsed());
        assertFalse(lawnMower.isActive());
        assertTrue(lawnMower.isAlive());
    }

    @Test
    void testActivate() {
        lawnMower.activate();

        assertTrue(lawnMower.isUsed());
        assertTrue(lawnMower.isActive());
    }

    @Test
    void testCannotActivateTwice() {
        lawnMower.activate();
        lawnMower.activate();

        assertTrue(lawnMower.isUsed());
    }

    @Test
    void testMovementWhenActive() {
        lawnMower.activate();
        int initialX = lawnMower.getPosition().getX();

        lawnMower.update(1000);

        assertTrue(lawnMower.getPosition().getX() > initialX);
    }
}
