package com.ldts.pvs.view.menus;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class InstructionsView {

    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.CYAN);
        graphics.putString(80, 5, "HOW TO PLAY");

        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString(60, 8, "OBJECTIVE: Defend your lawn from zombies!");
        graphics.putString(60, 10, "CONTROLS:");
        graphics.putString(60, 12, "  Keyboard: 1-9 (Select plant), S (Shovel), Q (Quit)");
        graphics.putString(60, 14, "  Mouse: Click hotbar/grid to select/place plants");
        graphics.putString(60, 16, "GAMEPLAY:");
        graphics.putString(60, 18, "  - Collect sun to buy plants");
        graphics.putString(60, 20, "  - Each plant costs sun");
        graphics.putString(60, 22, "  - Stop zombies from reaching your house!");

        graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
        graphics.putString(80, 28, "[ BACK TO MENU - Press Enter ]");
    }

    public boolean isClickingBack(int x, int y) {
        return y == 28 && x >= 90 && x <= 106;
    }
}
