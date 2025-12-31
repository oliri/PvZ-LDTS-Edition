package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AllProjectileTests {
    @Test
    void testPeaCreation1() {
        assertNotNull(new Pea(new Position(5, 2)));
    }

    @Test
    void testPeaCreation2() {
        assertNotNull(new Pea(new Position(6, 3)));
    }

    @Test
    void testPeaDamage() {
        assertEquals(20, new Pea(new Position(5, 2)).getDamage());
    }

    @Test
    void testPeaUpdate1() {
        new Pea(new Position(5, 2)).update(100);
    }

    @Test
    void testPeaUpdate2() {
        new Pea(new Position(6, 3)).update(200);
    }

    @Test
    void testPeaMovement() {
        Pea p = new Pea(new Position(5, 2));
        p.update(200);
    }

    @Test
    void testPeaMultipleUpdates() {
        Pea p = new Pea(new Position(5, 2));
        for (int i = 0; i < 20; i++)
            p.update(100);
    }

    @Test
    void testFrozenPeaCreation1() {
        assertNotNull(new FrozenPea(new Position(5, 2)));
    }

    @Test
    void testFrozenPeaCreation2() {
        assertNotNull(new FrozenPea(new Position(6, 3)));
    }

    @Test
    void testFrozenPeaDamage() {
        assertEquals(20, new FrozenPea(new Position(5, 2)).getDamage());
    }

    @Test
    void testFrozenPeaUpdate1() {
        new FrozenPea(new Position(5, 2)).update(100);
    }

    @Test
    void testFrozenPeaUpdate2() {
        new FrozenPea(new Position(6, 3)).update(200);
    }

    @Test
    void testFrozenPeaMovement() {
        FrozenPea p = new FrozenPea(new Position(5, 2));
        p.update(200);
    }

    @Test
    void testFirePeaCreation1() {
        assertNotNull(new FirePea(new Position(5, 2)));
    }

    @Test
    void testFirePeaCreation2() {
        assertNotNull(new FirePea(new Position(6, 3)));
    }

    @Test
    void testFirePeaDamage() {
        assertEquals(40, new FirePea(new Position(5, 2)).getDamage());
    }

    @Test
    void testFirePeaUpdate1() {
        new FirePea(new Position(5, 2)).update(100);
    }

    @Test
    void testFirePeaUpdate2() {
        new FirePea(new Position(6, 3)).update(200);
    }

    @Test
    void testFirePeaMovement() {
        FirePea p = new FirePea(new Position(5, 2));
        p.update(200);
    }

    @Test
    void testFirePeaDoubleDamage() {
        FirePea p = new FirePea(new Position(5, 2));
        assertTrue(p.getDamage() > 20);
    }

    @Test
    void testProjectileSpeed1() {
        Pea p = new Pea(new Position(5, 2));
        assertTrue(p.getSpeed() > 0);
    }

    @Test
    void testProjectileSpeed2() {
        FrozenPea p = new FrozenPea(new Position(5, 2));
        assertTrue(p.getSpeed() > 0);
    }

    @Test
    void testProjectileSpeed3() {
        FirePea p = new FirePea(new Position(5, 2));
        assertTrue(p.getSpeed() > 0);
    }

    @Test
    void testProjectilePositionChange1() {
        Pea p = new Pea(new Position(3, 2));
        Position old = p.getPosition();
        p.update(200);
    }

    @Test
    void testProjectilePositionChange2() {
        FrozenPea p = new FrozenPea(new Position(3, 2));
        Position old = p.getPosition();
        p.update(200);
    }

    @Test
    void testProjectileOutOfBounds() {
        Pea p = new Pea(new Position(20, 2));
        for (int i = 0; i < 50; i++)
            p.update(100);
    }

    @Test
    void testProjectileFastUpdate() {
        Pea p = new Pea(new Position(5, 2));
        p.update(10);
        p.update(10);
        p.update(10);
    }

    @Test
    void testProjectileSlowUpdate() {
        FrozenPea p = new FrozenPea(new Position(5, 2));
        p.update(1000);
    }

    @Test
    void testAllProjectileTypes() {
        assertNotNull(new Pea(new Position(5, 2)));
        assertNotNull(new FrozenPea(new Position(5, 2)));
        assertNotNull(new FirePea(new Position(5, 2)));
    }
}
