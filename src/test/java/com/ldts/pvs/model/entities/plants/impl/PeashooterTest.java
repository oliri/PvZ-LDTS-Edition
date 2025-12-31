package com.ldts.pvs.model.entities.plants.impl;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PeashooterTest {
    private Peashooter peashooter;
    private Position position;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        position = new Position(5, 1);
        peashooter = new Peashooter(position);
    }

    @Test
    void testInitialHealth() {
        assertEquals(100, peashooter.getHealth());
        assertEquals(100, peashooter.getMaxHealth());
    }

    @Test
    void testInitialPosition() {
        assertEquals(position, peashooter.getPosition());
    }

    @Test
    void testTakeDamage() {
        peashooter.takeDamage(30);
        assertEquals(70, peashooter.getHealth());
        assertFalse(peashooter.isDead());
    }

    @Test
    void testTakeFatalDamage() {
        peashooter.takeDamage(150);
        assertEquals(0, peashooter.getHealth());
        assertTrue(peashooter.isDead());
    }

    @Test
    void testIsAliveInitially() {
        assertFalse(peashooter.isDead());
    }

    @Test
    void testDieMethod() {
        peashooter.die();
        assertTrue(peashooter.isDead());
        assertEquals(0, peashooter.getHealth());
    }

    @Test
    void testCost() {
        assertEquals(100, peashooter.getCost());
    }

    @Test
    void testCooldown() {
        assertEquals(7500, peashooter.getCooldown());
    }

    @Test
    void testAttackDamage() {
        assertEquals(20, peashooter.getAttackDamage());
    }

    @Test
    void testFireRate() {
        assertEquals(1500, peashooter.getFireRate());
    }

    @Test
    void testCanShootInitially() {
        // Initial shot time is set to current time when lane is set
        peashooter.setLane(lane);
        long currentTime = System.currentTimeMillis();
        assertFalse(peashooter.canShoot(currentTime));
    }

    @Test
    void testCanShootAfterCooldown() {
        peashooter.setLane(lane);
        long currentTime = System.currentTimeMillis() + 2000; // After 1500ms fire rate
        assertTrue(peashooter.canShoot(currentTime));
    }

    @Test
    void testShootUpdatesTime() {
        peashooter.setLane(lane);
        long time1 = System.currentTimeMillis() + 2000;
        assertTrue(peashooter.canShoot(time1));

        peashooter.shoot(time1);
        assertFalse(peashooter.canShoot(time1));
    }

    @Test
    void testUpdateWithNoZombies() {
        when(lane.getZombies()).thenReturn(new ArrayList<>());
        peashooter.setLane(lane);

        peashooter.update(100);

        // Should not shoot when no zombies
        verify(lane, never()).addProjectile(any());
    }
}
