package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.impl.BasicZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ZombieTest {
    private BasicZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new BasicZombie(new Position(10, 2));
    }

    @Test
    void testGetDamage() {
        assertEquals(2, zombie.getDamage());
    }

    @Test
    void testGetHealth() {
        assertEquals(200, zombie.getHealth());
    }

    @Test
    void testIsDead() {
        assertFalse(zombie.isDead());
    }

    @Test
    void testTakeDamage() {
        zombie.takeDamage(50);
        assertEquals(150, zombie.getHealth());
    }

    @Test
    void testDie() {
        zombie.die();
        assertTrue(zombie.isDead());
    }

    @Test
    void testApplySlow() {
        zombie.applySlow();
        assertTrue(zombie.isSlowed());
    }

    @Test
    void testSetBlocked() {
        zombie.setBlocked(true);
        assertTrue(zombie.isBlocked());
    }
}
