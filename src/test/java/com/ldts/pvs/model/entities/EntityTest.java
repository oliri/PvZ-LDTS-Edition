package com.ldts.pvs.model.entities;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEntityTest {

    private class TestEntity extends GameEntity {
        public TestEntity(Position position) {
            super(position);
        }

        @Override
        public void update(long deltaTime) {
        }
    }

    @Test
    void testEntityCreation() {
        Position pos = new Position(5, 3);
        TestEntity entity = new TestEntity(pos);
        assertEquals(pos, entity.getPosition());
    }

    @Test
    void testEntityAliveInitially() {
        TestEntity entity = new TestEntity(new Position(0, 0));
        assertTrue(entity.isAlive());
    }

    @Test
    void testSetAlive() {
        TestEntity entity = new TestEntity(new Position(0, 0));
        entity.setAlive(false);
        assertFalse(entity.isAlive());
    }
}
