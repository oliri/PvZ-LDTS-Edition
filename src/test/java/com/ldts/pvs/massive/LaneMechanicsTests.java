package com.ldts.pvs.massive;

import com.ldts.pvs.model.arena.*;
import com.ldts.pvs.model.entities.plants.impl.*;
import com.ldts.pvs.model.entities.zombies.impl.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LaneMechanicsTests {
    @Test
    void lane0Create() {
        assertNotNull(new Lane(0, new Position(0, 0)));
    }

    @Test
    void lane1Create() {
        assertNotNull(new Lane(1, new Position(0, 1)));
    }

    @Test
    void lane2Create() {
        assertNotNull(new Lane(2, new Position(0, 2)));
    }

    @Test
    void lane3Create() {
        assertNotNull(new Lane(3, new Position(0, 3)));
    }

    @Test
    void lane4Create() {
        assertNotNull(new Lane(4, new Position(0, 4)));
    }

    @Test
    void laneEmptyPlants() {
        assertEquals(0, new Lane(0, new Position(0, 0)).getPlants().size());
    }

    @Test
    void laneEmptyZombies() {
        assertEquals(0, new Lane(0, new Position(0, 0)).getZombies().size());
    }

    @Test
    void laneEmptyProjectiles() {
        assertEquals(0, new Lane(0, new Position(0, 0)).getProjectiles().size());
    }

    @Test
    void laneAdd1Plant() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Sunflower(new Position(2, 0)));
        assertEquals(1, l.getPlants().size());
    }

    @Test
    void laneAdd2Plants() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Sunflower(new Position(2, 0)));
        l.addPlant(new Peashooter(new Position(3, 0)));
        assertEquals(2, l.getPlants().size());
    }

    @Test
    void laneAdd5Plants() {
        Lane l = new Lane(0, new Position(0, 0));
        for (int i = 0; i < 5; i++)
            l.addPlant(new Sunflower(new Position(2 + i, 0)));
        assertEquals(5, l.getPlants().size());
    }

    @Test
    void laneAdd1Zombie() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addZombie(new BasicZombie(new Position(10, 0)));
        assertEquals(1, l.getZombies().size());
    }

    @Test
    void laneAdd3Zombies() {
        Lane l = new Lane(0, new Position(0, 0));
        for (int i = 0; i < 3; i++)
            l.addZombie(new BasicZombie(new Position(10 + i, 0)));
        assertEquals(3, l.getZombies().size());
    }

    @Test
    void laneAddProjectile() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addProjectile(new com.ldts.pvs.model.entities.projectiles.impl.Pea(new Position(5, 0)));
        assertEquals(1, l.getProjectiles().size());
    }

    @Test
    void laneRemovePlant() {
        Lane l = new Lane(0, new Position(0, 0));
        Sunflower s = new Sunflower(new Position(2, 0));
        l.addPlant(s);
        l.removePlant(s);
        assertEquals(0, l.getPlants().size());
    }

    @Test
    void laneRemoveZombie() {
        Lane l = new Lane(0, new Position(0, 0));
        BasicZombie z = new BasicZombie(new Position(10, 0));
        l.addZombie(z);
        l.removeZombie(z);
        assertEquals(0, l.getZombies().size());
    }

    @Test
    void laneRemoveProjectile() {
        Lane l = new Lane(0, new Position(0, 0));
        com.ldts.pvs.model.entities.projectiles.impl.Pea p = new com.ldts.pvs.model.entities.projectiles.impl.Pea(
                new Position(5, 0));
        l.addProjectile(p);
        l.removeProjectile(p);
        assertEquals(0, l.getProjectiles().size());
    }

    @Test
    void laneGetPlantAtPosition() {
        Lane l = new Lane(0, new Position(0, 0));
        Sunflower s = new Sunflower(new Position(2, 0));
        l.addPlant(s);
        assertNotNull(l.getPlantAt(new Position(2, 0)));
    }

    @Test
    void laneGetPlantAtEmpty() {
        Lane l = new Lane(0, new Position(0, 0));
        assertNull(l.getPlantAt(new Position(5, 0)));
    }

    @Test
    void laneLawnMowerPresent() {
        Lane l = new Lane(0, new Position(0, 0));
        assertNotNull(l.getLawnMower());
    }

    @Test
    void laneLawnMowerUnused() {
        Lane l = new Lane(0, new Position(0, 0));
        assertFalse(l.getLawnMower().isUsed());
    }

    @Test
    void laneLawnMowerActivate() {
        Lane l = new Lane(0, new Position(0, 0));
        l.getLawnMower().activate();
        assertTrue(l.getLawnMower().isUsed());
    }

    @Test
    void laneMixedEntities() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Sunflower(new Position(2, 0)));
        l.addPlant(new Peashooter(new Position(3, 0)));
        l.addZombie(new BasicZombie(new Position(10, 0)));
        l.addProjectile(new com.ldts.pvs.model.entities.projectiles.impl.Pea(new Position(5, 0)));

        assertEquals(2, l.getPlants().size());
        assertEquals(1, l.getZombies().size());
        assertEquals(1, l.getProjectiles().size());
    }

    @Test
    void laneGetAllPlants() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addPlant(new Sunflower(new Position(2, 0)));
        assertNotNull(l.getPlants());
    }

    @Test
    void laneGetAllZombies() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addZombie(new BasicZombie(new Position(10, 0)));
        assertNotNull(l.getZombies());
    }

    @Test
    void laneGetAllProjectiles() {
        Lane l = new Lane(0, new Position(0, 0));
        l.addProjectile(new com.ldts.pvs.model.entities.projectiles.impl.Pea(new Position(5, 0)));
        assertNotNull(l.getProjectiles());
    }
}
