package com.ldts.pvs.model.entities;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Peashooter;
import com.ldts.pvs.model.entities.plants.impl.WallNut;
import com.ldts.pvs.model.entities.zombies.impl.BasicZombie;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntityTest {

    @Test
    void testPlantInitialization() {
        Position pos = new Position(3, 2);
        Peashooter plant = new Peashooter(pos);

        assertEquals(pos, plant.getPosition());
        assertTrue(plant.isAlive());
        assertEquals(100, plant.getCost());
    }

    @Test
    void testZombieInitialization() {
        Position pos = new Position(8, 2);
        BasicZombie zombie = new BasicZombie(pos);

        assertEquals(pos, zombie.getPosition());
        assertTrue(zombie.isAlive());
        assertTrue(zombie.getHealth() > 0);
    }

    @Test
    void testPlantTakesDamage() {
        Position pos = new Position(3, 2);
        WallNut plant = new WallNut(pos);
        int initialHealth = plant.getHealth();

        plant.takeDamage(50);

        assertEquals(initialHealth - 50, plant.getHealth());
        assertTrue(plant.isAlive());
    }

    @Test
    void testPlantDiesWhenHealthZero() {
        Position pos = new Position(3, 2);
        WallNut plant = new WallNut(pos);

        plant.takeDamage(10000);

        assertFalse(plant.isAlive());
    }

    @Test
    void testZombieTakesDamage() {
        Position pos = new Position(8, 2);
        BasicZombie zombie = new BasicZombie(pos);
        int initialHealth = zombie.getHealth();

        zombie.takeDamage(50);

        assertEquals(initialHealth - 50, zombie.getHealth());
        assertTrue(zombie.isAlive());
    }
}
