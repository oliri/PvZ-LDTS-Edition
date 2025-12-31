package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PeaTest {
    private Pea pea;

    @BeforeEach
    void setUp() {
        pea = new Pea(new Position(5, 2));
    }

    @Test
    void testInitialPosition() {
        assertEquals(5, pea.getPosition().getX());
        assertEquals(2, pea.getPosition().getY());
    }

    @Test
    void testDamage() {
        assertEquals(20, pea.getDamage());
    }
}
