package com.ldts.pvs;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Peashooter;
import com.ldts.pvs.model.entities.plants.impl.Sunflower;
import com.ldts.pvs.model.entities.plants.impl.WallNut;
import com.ldts.pvs.model.entities.zombies.impl.BasicZombie;
import com.ldts.pvs.model.game.GameState;
import com.ldts.pvs.view.GameView;
import com.ldts.pvs.view.LanternaGui;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class Application {
    public static void main(String[] args) throws IOException {
        // Create arena and game state
        Arena arena = new Arena(9, 5, 5);
        GameState gameState = new GameState();

        // Add some demo plants to show
        arena.placePlant(new Sunflower(new Position(1, 1)), new Position(1, 1));
        arena.placePlant(new Peashooter(new Position(3, 2)), new Position(3, 2));
        arena.placePlant(new WallNut(new Position(2, 3)), new Position(2, 3));

        // Add some demo zombies
        arena.getLane(1).addZombie(new BasicZombie(new Position(7, 1)));
        arena.getLane(3).addZombie(new BasicZombie(new Position(8, 3)));

        // Create GUI and view
        LanternaGui gui = new LanternaGui(80, 30);
        GameView view = new GameView(gui);

        // Simple game loop - press 'q' to quit
        boolean running = true;
        while (running) {
            gui.clear();
            view.draw(arena, gameState);
            gui.refresh();

            KeyStroke key = gui.getNextAction();
            if (key != null && key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
                running = false;
            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }

        gui.close();
    }
}
