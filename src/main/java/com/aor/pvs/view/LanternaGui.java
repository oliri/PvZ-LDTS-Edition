package com.aor.pvs.view;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;

public class LanternaGui implements Gui {
    @Override
    public void clear() {
    }

    @Override
    public void refresh() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public KeyStroke getNextAction() throws IOException {
        return null;
    }

    @Override
    public TextGraphics createTextGraphics() {
        return null;
    }

    @Override
    public void drawText(int x, int y, String text, String color) {
    }

    @Override
    public void drawCharacter(int x, int y, char c, String color) {
    }
}
