package com.ldts.pvs.massive;

import com.ldts.pvs.model.arena.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LawnMowerTests {
    @Test
    void lmCreation() {
        assertNotNull(new LawnMower(new Position(0, 0)));
    }

    @Test
    void lmPosition() {
        LawnMower lm = new LawnMower(new Position(0, 2));
        assertEquals(0, lm.getPosition().getX());
    }

    @Test
    void lmNotUsed() {
        assertFalse(new LawnMower(new Position(0, 0)).isUsed());
    }

    @Test
    void lmActivate() {
        LawnMower lm = new LawnMower(new Position(0, 0));
        lm.activate();
        assertTrue(lm.isUsed());
    }

    @Test
    void lmUpdate1() {
        LawnMower lm = new LawnMower(new Position(0, 0));
        lm.update(100);
    }

    @Test
    void lmUpdate2() {
        LawnMower lm = new LawnMower(new Position(0, 0));
        lm.activate();
        lm.update(100);
    }

    @Test
    void lmMultipleUpdates() {
        LawnMower lm = new LawnMower(new Position(0, 0));
        for (int i = 0; i < 10; i++)
            lm.update(100);
    }

    @Test
    void lmActivateTwice() {
        LawnMower lm = new LawnMower(new Position(0, 0));
        lm.activate();
        lm.activate();
        assertTrue(lm.isUsed());
    }

    @Test
    void lmDifferentPos() {
        LawnMower lm1 = new LawnMower(new Position(0, 0));
        LawnMower lm2 = new LawnMower(new Position(0, 1));
        LawnMower lm3 = new LawnMower(new Position(0, 2));
        assertNotEquals(lm1.getPosition(), lm2.getPosition());
    }

    @Test
    void lmAlive() {
        assertTrue(new LawnMower(new Position(0, 0)).isAlive());
    }
}
