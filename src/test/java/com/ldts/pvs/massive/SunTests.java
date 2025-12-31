package com.ldts.pvs.massive;

import com.ldts.pvs.model.arena.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SunTests {
    @Test
    void sunValue() {
        assertEquals(50, new Sun(new Position(5, 2)).getValue());
    }

    @Test
    void sunPosition() {
        Sun s = new Sun(new Position(5, 2));
        assertEquals(5, s.getPosition().getX());
        assertEquals(2, s.getPosition().getY());
    }

    @Test
    void sunAlive() {
        Sun s = new Sun(new Position(5, 2));
        assertTrue(s.isAlive());
    }

    @Test
    void sunUpdate1() {
        Sun s = new Sun(new Position(5, 2));
        s.update(100);
    }

    @Test
    void sunUpdate2() {
        Sun s = new Sun(new Position(5, 2));
        s.update(1000);
    }

    @Test
    void sunUpdate3() {
        Sun s = new Sun(new Position(5, 2));
        s.update(5000);
    }

    @Test
    void sunNotExpired() {
        Sun s = new Sun(new Position(5, 2));
        assertFalse(s.isExpired(System.currentTimeMillis()));
    }

    @Test
    void sunNotExpiredSoon() {
        Sun s = new Sun(new Position(5, 2));
        assertFalse(s.isExpired(System.currentTimeMillis() + 5000));
    }

    @Test
    void sunMultipleUpdates() {
        Sun s = new Sun(new Position(5, 2));
        for (int i = 0; i < 10; i++)
            s.update(500);
    }

    @Test
    void sunCreate1() {
        assertNotNull(new Sun(new Position(2, 1)));
    }

    @Test
    void sunCreate2() {
        assertNotNull(new Sun(new Position(5, 3)));
    }

    @Test
    void sunCreate3() {
        assertNotNull(new Sun(new Position(8, 4)));
    }

    @Test
    void sunPositions() {
        Sun s1 = new Sun(new Position(0, 0));
        Sun s2 = new Sun(new Position(5, 5));
        Sun s3 = new Sun(new Position(10, 10));
        assertNotEquals(s1.getPosition(), s2.getPosition());
    }
}
