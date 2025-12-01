package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.SpecialZombie;

public class FootballZombie extends SpecialZombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 10;
    private static final int SPEED = 2; // Very fast!
    private int helmetArmor = 350;

    public FootballZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, SPEED);
    }

    @Override
    public void takeDamage(int damage) {
        if (helmetArmor > 0) {
            int armorDamage = Math.min(helmetArmor, damage);
            helmetArmor -= armorDamage;
            damage -= armorDamage;
        }

        if (damage > 0) {
            super.takeDamage(damage);
        }
    }

    public int getHelmetArmor() {
        return helmetArmor;
    }
}
