package com.ldts.pvs.model.arena;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MassiveArenaTests {
    @Test
    void testArenaCreate1() {
        assertNotNull(new Arena(12, 5, 5));
    }

    @Test
    void testArenaCreate2() {
        assertNotNull(new Arena(10, 5, 5));
    }

    @Test
    void testArenaCreate3() {
        assertNotNull(new Arena(15, 6, 6));
    }

    @Test
    void testArenaWidth1() {
        assertEquals(9, new Arena(9, 5, 5).getWidth());
    }

    @Test
    void testArenaWidth2() {
        assertEquals(12, new Arena(12, 5, 5).getWidth());
    }

    @Test
    void testArenaLaneCount1() {
        assertEquals(5, new Arena(12, 5, 5).getNumLanes());
    }

    @Test
    void testArenaLaneCount2() {
        assertEquals(6, new Arena(12, 6, 6).getNumLanes());
    }

    @Test
    void testArenaGetLane0() {
        assertNotNull(new Arena(12, 5, 5).getLane(0));
    }

    @Test
    void testArenaGetLane1() {
        assertNotNull(new Arena(12, 5, 5).getLane(1));
    }

    @Test
    void testArenaGetLane2() {
        assertNotNull(new Arena(12, 5, 5).getLane(2));
    }

    @Test
    void testArenaGetLane3() {
        assertNotNull(new Arena(12, 5, 5).getLane(3));
    }

    @Test
    void testArenaGetLane4() {
        assertNotNull(new Arena(12, 5, 5).getLane(4));
    }

    @Test
    void testArenaGetAllLanes() {
        Arena a = new Arena(12, 5, 5);
        assertEquals(5, a.getLanes().size());
    }

    @Test
    void testArenaCanPlaceAt1() {
        assertTrue(new Arena(12, 5, 5).canPlacePlant(new Position(3, 2)));
    }

    @Test
    void testArenaCanPlaceAt2() {
        assertTrue(new Arena(12, 5, 5).canPlacePlant(new Position(5, 3)));
    }

    @Test
    void testArenaCanPlaceAt3() {
        assertTrue(new Arena(12, 5, 5).canPlacePlant(new Position(2, 1)));
    }

    @Test
    void testArenaCannotPlaceOutOfBounds1() {
        assertFalse(new Arena(12, 5, 5).canPlacePlant(new Position(-1, 2)));
    }

    @Test
    void testArenaCannotPlaceOutOfBounds2() {
        assertFalse(new Arena(12, 5, 5).canPlacePlant(new Position(20, 2)));
    }

    @Test
    void testArenaCannotPlaceOutOfBounds3() {
        assertFalse(new Arena(12, 5, 5).canPlacePlant(new Position(3, -1)));
    }

    @Test
    void testArenaCannotPlaceOutOfBounds4() {
        assertFalse(new Arena(12, 5, 5).canPlacePlant(new Position(3, 10)));
    }

    @Test
    void testArenaAddSun1() {
        Arena a = new Arena(12, 5, 5);
        a.addSun(new Sun(new Position(5, 2)));
        assertEquals(1, a.getSuns().size());
    }

    @Test
    void testArenaAddSun2() {
        Arena a = new Arena(12, 5, 5);
        a.addSun(new Sun(new Position(6, 3)));
        assertEquals(1, a.getSuns().size());
    }

    @Test
    void testArenaRemoveSun1() {
        Arena a = new Arena(12, 5, 5);
        Sun s = new Sun(new Position(5, 2));
        a.addSun(s);
        a.removeSun(s);
        assertEquals(0, a.getSuns().size());
    }

    @Test
    void testArenaMultipleSuns() {
        Arena a = new Arena(12, 5, 5);
        a.addSun(new Sun(new Position(2, 1)));
        a.addSun(new Sun(new Position(5, 2)));
        a.addSun(new Sun(new Position(8, 3)));
        assertEquals(3, a.getSuns().size());
    }

    @Test
    void testArenaEachLaneHasLawnMower() {
        Arena a = new Arena(12, 5, 5);
        for (int i = 0; i < 5; i++) {
            assertNotNull(a.getLane(i).getLawnMower());
        }
    }

    @Test
    void testArenaLawnMowersUnused() {
        Arena a = new Arena(12, 5, 5);
        for (int i = 0; i < 5; i++) {
            assertFalse(a.getLane(i).getLawnMower().isUsed());
        }
    }

    @Test
    void testArenaSpawnZombieInLane() {
        Arena a = new Arena(12, 5, 5);
        a.getLane(2).addZombie(new com.ldts.pvs.model.entities.zombies.impl.BasicZombie(new Position(11, 2)));
        assertEquals(1, a.getLane(2).getZombies().size());
    }

    @Test
    void testArenaSpawnMultipleZombies() {
        Arena a = new Arena(12, 5, 5);
        a.getLane(0).addZombie(new com.ldts.pvs.model.entities.zombies.impl.BasicZombie(new Position(11, 0)));
        a.getLane(1).addZombie(new com.ldts.pvs.model.entities.zombies.impl.BasicZombie(new Position(11, 1)));
        a.getLane(2).addZombie(new com.ldts.pvs.model.entities.zombies.impl.BasicZombie(new Position(11, 2)));
    }
}
