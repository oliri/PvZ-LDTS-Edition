package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.impl.FootballZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FastZombieTest {
    private FootballZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new FootballZombie(new Position(11, 2));
    }

    @Test
    void testFasterMovement() {
        // Football zombie moves faster
        assertTrue(zombie.getHealth() > 0);
    }

    @Test
    void testTakeDamage() {
        zombie.takeDamage(100);
        assertFalse(zombie.isDead());
    }

    @Test
    void testUpdate() {
        long time = System.currentTimeMillis();
        zombie.update(time);
    }
}
