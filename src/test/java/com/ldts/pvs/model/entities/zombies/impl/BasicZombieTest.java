package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BasicZombieTest {
    private BasicZombie zombie;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(10, 2);
        zombie = new BasicZombie(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(200, zombie.getHealth());
        assertEquals(200, zombie.getMaxHealth());
    }

    @Test
    void testInitialPosition() {
        assertEquals(position, zombie.getPosition());
    }

    @Test
    void testTakeDamage() {
        zombie.takeDamage(50);
        assertEquals(150, zombie.getHealth());
        assertFalse(zombie.isDead());
    }

    @Test
    void testTakeFatalDamage() {
        zombie.takeDamage(250);
        assertTrue(zombie.isDead());
        // health becomes 0 or negative when zombie dies
        assertTrue(zombie.getHealth() <= 0);
    }

    @Test
    void testIsAliveInitially() {
        assertFalse(zombie.isDead());
    }

    @Test
    void testDieMethod() {
        zombie.die();
        assertTrue(zombie.isDead());
    }

    @Test
    void testDamageValue() {
        assertEquals(2, zombie.getDamage());
    }
}
