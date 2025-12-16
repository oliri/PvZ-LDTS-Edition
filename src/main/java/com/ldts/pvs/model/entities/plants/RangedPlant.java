package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import com.ldts.pvs.model.entities.projectiles.impl.Pea;

// Base class for plants that shoot projectiles
public abstract class RangedPlant extends Plant {
    protected int attackDamage;
    protected long fireRate;
    protected long lastShotTime = 0;
    protected Lane lane;

    public RangedPlant(Position position, int maxHealth, int cost, long cooldown, int attackDamage, long fireRate) {
        super(position, maxHealth, cost, cooldown);
        this.attackDamage = attackDamage;
        this.fireRate = fireRate;
    }

    public void setLane(Lane lane) {
        this.lane = lane;
        this.lastShotTime = System.currentTimeMillis(); // Prevent immediate shooting
    }

    @Override
    public void update(long deltaTime) {
        long currentTime = System.currentTimeMillis();

        // Shoot if zombies in lane and enough time passed
        if (lane != null && !lane.getZombies().isEmpty() && canShoot(currentTime)) {
            Position projectilePos = new Position(position.getX() + 1, position.getY());
            Projectile projectile = createProjectile(projectilePos);
            lane.addProjectile(projectile);
            shoot(currentTime);
        }
    }

    // Check if enough time has passed to shoot again
    public boolean canShoot(long currentTime) {
        return (currentTime - lastShotTime) >= fireRate;
    }

    // Update last shot time
    public void shoot(long currentTime) {
        this.lastShotTime = currentTime;
    }

    // Override this to create different projectile types
    protected Projectile createProjectile(Position position) {
        return new Pea(position);
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public long getFireRate() {
        return fireRate;
    }
}
