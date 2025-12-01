package com.ldts.pvs.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class LanternaGui implements Gui {
    private final Screen screen;
    private final SpriteImageLoader spriteLoader;

    public LanternaGui(int width, int height) throws IOException {
        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .createTerminal();

        this.screen = new TerminalScreen(terminal);
        this.spriteLoader = new SpriteImageLoader();

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public KeyStroke getNextAction() throws IOException {
        return screen.pollInput();
    }

    @Override
    public TextGraphics createTextGraphics() {
        return screen.newTextGraphics();
    }

    @Override
    public void drawText(int x, int y, String text, String color) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(parseColor(color));
        graphics.putString(x, y, text);
    }

    @Override
    public void drawCharacter(int x, int y, char c, String color) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(parseColor(color));
        graphics.setCharacter(x, y, c);
    }
    public SpriteImageLoader getSpriteLoader() {
        return spriteLoader;
    }

    public Screen getScreen() {
        return screen;
    }

    private TextColor parseColor(String color) {
        switch (color.toUpperCase()) {
            case "WHITE": return TextColor.ANSI.WHITE;
            case "BLACK": return TextColor.ANSI.BLACK;
            case "RED": return TextColor.ANSI.RED;
            case "GREEN": return TextColor.ANSI.GREEN;
            case "BLUE": return TextColor.ANSI.BLUE;
            case "YELLOW": return TextColor.ANSI.YELLOW;
            case "CYAN": return TextColor.ANSI.CYAN;
            case "MAGENTA": return TextColor.ANSI.MAGENTA;
            default: return TextColor.ANSI.WHITE;
        }
    }
}
