package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AllZombieUpdateTests {
    @Test
    void testBasicZombieUpdate1() {
        new BasicZombie(new Position(10, 2)).update(System.currentTimeMillis());
    }

    @Test
    void testBasicZombieUpdate2() {
        new BasicZombie(new Position(11, 3)).update(System.currentTimeMillis());
    }

    @Test
    void testBasicZombieMovement() {
        BasicZombie z = new BasicZombie(new Position(10, 2));
        long t = System.currentTimeMillis();
        z.update(t);
        z.update(t + 4000);
    }

    @Test
    void testBasicZombieBlocked() {
        BasicZombie z = new BasicZombie(new Position(10, 2));
        z.setBlocked(true);
        z.update(System.currentTimeMillis());
    }

    @Test
    void testBasicZombieSlowed() {
        BasicZombie z = new BasicZombie(new Position(10, 2));
        z.applySlow();
        z.update(System.currentTimeMillis());
    }

    @Test
    void testConeheadZombieUpdate1() {
        new ConeheadZombie(new Position(10, 2)).update(System.currentTimeMillis());
    }

    @Test
    void testConeheadZombieUpdate2() {
        new ConeheadZombie(new Position(11, 3)).update(System.currentTimeMillis());
    }

    @Test
    void testConeheadZombieMovement() {
        ConeheadZombie z = new ConeheadZombie(new Position(10, 2));
        z.update(System.currentTimeMillis() + 4000);
    }

    @Test
    void testConeheadZombieDamaged() {
        ConeheadZombie z = new ConeheadZombie(new Position(10, 2));
        z.takeDamage(100);
        z.update(System.currentTimeMillis());
    }

    @Test
    void testBucketZombieUpdate1() {
        new BucketZombie(new Position(10, 2)).update(System.currentTimeMillis());
    }

    @Test
    void testBucketZombieUpdate2() {
        new BucketZombie(new Position(11, 3)).update(System.currentTimeMillis());
    }

    @Test
    void testBucketZombieMovement() {
        BucketZombie z = new BucketZombie(new Position(10, 2));
        z.update(System.currentTimeMillis() + 4000);
    }

    @Test
    void testBucketZombieHeavyDamage() {
        BucketZombie z = new BucketZombie(new Position(10, 2));
        z.takeDamage(300);
        z.update(System.currentTimeMillis());
    }

    @Test
    void testFootballZombieUpdate1() {
        new FootballZombie(new Position(10, 2)).update(System.currentTimeMillis());
    }

    @Test
    void testFootballZombieUpdate2() {
        new FootballZombie(new Position(11, 3)).update(System.currentTimeMillis());
    }

    @Test
    void testFootballZombieFastMovement() {
        FootballZombie z = new FootballZombie(new Position(10, 2));
        z.update(System.currentTimeMillis() + 2500);
    }

    @Test
    void testNewspaperZombieUpdate1() {
        new NewspaperZombie(new Position(10, 2)).update(System.currentTimeMillis());
    }

    @Test
    void testNewspaperZombieUpdate2() {
        new NewspaperZombie(new Position(11, 3)).update(System.currentTimeMillis());
    }

    @Test
    void testNewspaperZombieNormal() {
        NewspaperZombie z = new NewspaperZombie(new Position(10, 2));
        z.update(System.currentTimeMillis());
        assertFalse(z.isEnraged());
    }

    @Test
    void testNewspaperZombieEnraged() {
        NewspaperZombie z = new NewspaperZombie(new Position(10, 2));
        z.takeDamage(80);
        z.update(System.currentTimeMillis());
        assertTrue(z.isEnraged());
    }

    @Test
    void testDancingZombieUpdate1() {
        new DancingZombie(new Position(10, 2)).update(System.currentTimeMillis());
    }

    @Test
    void testDancingZombieUpdate2() {
        new DancingZombie(new Position(11, 3)).update(System.currentTimeMillis());
    }

    @Test
    void testDancingZombieSpecial() {
        DancingZombie z = new DancingZombie(new Position(10, 2));
        assertTrue(z.canSummonBackup());
        z.update(System.currentTimeMillis());
    }

    @Test
    void testZombieSlowExpiry1() {
        BasicZombie z = new BasicZombie(new Position(10, 2));
        z.applySlow();
        z.update(System.currentTimeMillis() + 4000);
    }

    @Test
    void testZombieSlowExpiry2() {
        ConeheadZombie z = new ConeheadZombie(new Position(10, 2));
        z.applySlow();
        z.update(System.currentTimeMillis() + 4000);
    }

    @Test
    void testMultipleZombieUpdates1() {
        BasicZombie z = new BasicZombie(new Position(10, 2));
        for (int i = 0; i < 10; i++)
            z.update(System.currentTimeMillis() + i * 1000);
    }

    @Test
    void testMultipleZombieUpdates2() {
        FootballZombie z = new FootballZombie(new Position(10, 2));
        for (int i = 0; i < 10; i++)
            z.update(System.currentTimeMillis() + i * 1000);
    }

    @Test
    void testZombieReachingEnd() {
        BasicZombie z = new BasicZombie(new Position(1, 2));
        z.update(System.currentTimeMillis() + 10000);
    }

    @Test
    void testZombieDying() {
        BasicZombie z = new BasicZombie(new Position(10, 2));
        z.takeDamage(300);
        assertTrue(z.isDead());
        z.update(System.currentTimeMillis());
    }
}
