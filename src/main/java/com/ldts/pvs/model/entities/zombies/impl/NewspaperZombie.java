package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.FastZombie;

public class NewspaperZombie extends FastZombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 10;
    private static final int NORMAL_SPEED = 1;
    private static final int ENRAGED_SPEED = 2;
    private int newspaperHealth = 75;
    private boolean enraged = false;

    public NewspaperZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, NORMAL_SPEED);
    }

    @Override
    public void takeDamage(int damage) {
        if (newspaperHealth > 0) {
            int newspaperDamage = Math.min(newspaperHealth, damage);
            newspaperHealth -= newspaperDamage;
            damage -= newspaperDamage;

            if (newspaperHealth <= 0 && !enraged) {
                enraged = true;
                this.speed = ENRAGED_SPEED; // Speeds up!
            }
        }

        if (damage > 0) {
            super.takeDamage(damage);
        }
    }

    public boolean isEnraged() {
        return enraged;
    }
}
