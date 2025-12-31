package com.ldts.pvs.model.entities.projectiles.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FirePeaTest {
    private FirePea pea;

    @BeforeEach
    void setUp() {
        pea = new FirePea(new Position(7, 1));
    }

    @Test
    void testDamage() {
        assertEquals(40, pea.getDamage());
    }
}
