package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FrozenPeaTest {
    private FrozenPea pea;

    @BeforeEach
    void setUp() {
        pea = new FrozenPea(new Position(6, 3));
    }

    @Test
    void testDamage() {
        assertEquals(20, pea.getDamage());
    }
}
