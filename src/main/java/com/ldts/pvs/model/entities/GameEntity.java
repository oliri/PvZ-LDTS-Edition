package com.ldts.pvs.model.entities;

import com.ldts.pvs.model.arena.Position;

public abstract class GameEntity {
    protected Position position;
    protected boolean alive;

    public GameEntity(Position position) {
        this.position = position;
        this.alive = true;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public abstract void update(long deltaTime);
}
