package com.ldts.pvs.model.entities.zombies;

import com.ldts.pvs.model.arena.Position;

public abstract class TankZombie extends Zombie {
    protected int armor;

    public TankZombie(Position position, int maxHealth, int damage, int speed, int armor) {
        super(position, maxHealth, damage, speed);
        this.armor = armor;
    }

    @Override
    public void takeDamage(int damage) {
        if (armor > 0) {
            // Armor absorbs damage first
            int armorDamage = Math.min(armor, damage);
            armor -= armorDamage;
            damage -= armorDamage;
        }

        if (damage > 0) {
            super.takeDamage(damage);
        }
    }

    public int getArmor() {
        return armor;
    }
}
