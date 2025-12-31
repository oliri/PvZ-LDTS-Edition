package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.impl.BucketZombie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TankZombieTest {
    private BucketZombie zombie;

    @BeforeEach
    void setUp() {
        zombie = new BucketZombie(new Position(11, 3));
    }

    @Test
    void testHighHealth() {
        assertTrue(zombie.getHealth() > 500);
    }

    @Test
    void testSurvivesHeavyDamage() {
        zombie.takeDamage(300);
        assertFalse(zombie.isDead());
    }

    @Test
    void testGetDamage() {
        assertEquals(2, zombie.getDamage());
    }
}
