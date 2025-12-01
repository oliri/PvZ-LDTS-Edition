package com.ldts.pvs.view;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public interface Gui {
    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    KeyStroke getNextAction() throws IOException;

    TextGraphics createTextGraphics();

    void drawText(int x, int y, String text, String color);

    void drawCharacter(int x, int y, char c, String color);
}
