package com.ldts.pvs.model.entities.projectiles;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.projectiles.impl.Pea;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileTest {
    private Pea projectile;

    @BeforeEach
    void setUp() {
        projectile = new Pea(new Position(5, 2));
    }

    @Test
    void testGetDamage() {
        assertEquals(20, projectile.getDamage());
    }

    @Test
    void testGetSpeed() {
        assertTrue(projectile.getSpeed() > 0);
    }

    @Test
    void testGetPosition() {
        assertNotNull(projectile.getPosition());
    }

    @Test
    void testUpdate() {
        Position oldPos = projectile.getPosition();
        projectile.update(200);
        // Position should change after update
    }
}
