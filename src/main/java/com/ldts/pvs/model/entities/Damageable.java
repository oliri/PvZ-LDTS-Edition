package com.ldts.pvs.model.entities;

public interface Damageable {
    void takeDamage(int damage);

    int getHealth();

    int getMaxHealth();

    boolean isDead();

    void die();
}
