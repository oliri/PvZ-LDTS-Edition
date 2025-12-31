package com.ldts.pvs.model.entities.zombies.impl;

import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.zombies.Zombie;
public class NewspaperZombie extends Zombie {
    private static final int MAX_HEALTH = 100;
    private static final int DAMAGE = 2;
    private static final long NORMAL_DELAY = 3000;
    private static final long ENRAGED_DELAY = 1500; 

    private int newspaperHealth = 75; 
    private boolean enraged = false;

    public NewspaperZombie(Position position) {
        super(position, MAX_HEALTH, DAMAGE, NORMAL_DELAY);
    }

    @Override
    public void takeDamage(int damage) {
        
        if (newspaperHealth > 0) {
            int newspaperDamage = Math.min(newspaperHealth, damage);
            newspaperHealth -= newspaperDamage;
            damage -= newspaperDamage;

            
            if (newspaperHealth <= 0 && !enraged) {
                enraged = true;
                this.movementDelay = ENRAGED_DELAY;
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
