package com.ldts.pvs.view.menus;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class MainMenuView {
    private static final int CENTER_X = 120;
    private static final int TITLE_Y = 15;
    private static final int MENU_START_Y = 25;

    private int selectedOption = 0; 

    public void draw(TextGraphics graphics) {
        
        graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
        String title = "PLANTS VS ZOMBIES";
        graphics.putString(CENTER_X - title.length() / 2, TITLE_Y, title);

        
        drawOption(graphics, 0, "PLAY", MENU_START_Y);
        drawOption(graphics, 1, "INSTRUCTIONS", MENU_START_Y + 2);
        drawOption(graphics, 2, "QUIT", MENU_START_Y + 4);
    }

    private void drawOption(TextGraphics graphics, int option, String text, int y) {
        int actualY = y + (option - 0) * 2;
        if (option == selectedOption) {
            graphics.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
            graphics.putString(CENTER_X - text.length() / 2 - 3, actualY, "> " + text + " <");
        } else {
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            graphics.putString(CENTER_X - text.length() / 2, actualY, text);
        }
    }

    public void selectNext() {
        selectedOption = (selectedOption + 1) % 3;
    }

    public void selectPrevious() {
        selectedOption = (selectedOption - 1 + 3) % 3;
    }

    public void setSelected(int option) {
        if (option >= 0 && option < 3) {
            selectedOption = option;
        }
    }

    public int getSelected() {
        return selectedOption;
    }

    
    public boolean isClickingOption(int x, int y, int option) {
        int optionY = MENU_START_Y + option * 2;
        String[] texts = { "PLAY", "INSTRUCTIONS", "QUIT" };
        String text = texts[option];
        int startX = CENTER_X - text.length() / 2 - 3;
        int endX = CENTER_X + text.length() / 2 + 3;

        return y == optionY && x >= startX && x <= endX;
    }
}
