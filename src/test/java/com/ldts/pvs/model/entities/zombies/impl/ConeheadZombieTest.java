package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConeheadZombieTest {
    private ConeheadZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new ConeheadZombie(new Position(10, 2));
    }

    @Test
    void testInitialHealth() {
        assertEquals(370, zombie.getHealth());
    }

    @Test
    void testDamage() {
        assertEquals(2, zombie.getDamage());
    }

    @Test
    void testTakeDamage() {
        zombie.takeDamage(100);
        assertEquals(270, zombie.getHealth());
    }

    @Test
    void testStrongerThanBasic() {
        BasicZombie basic = new BasicZombie(new Position(10, 2));
        assertTrue(zombie.getHealth() > basic.getHealth());
    }
}
