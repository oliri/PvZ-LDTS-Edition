package com.ldts.pvs.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;

public class LanternaGui implements Gui {
    private final AWTTerminalFrame terminal;
    private final Screen screen;
    private final SpriteImageLoader spriteLoader;
    private MouseEvent lastMouseEvent;

    public LanternaGui(int width, int height) throws IOException {
        // Create small font for more screen space (size 10 = readable but compact)
        java.awt.Font font = new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 10);
        com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration fontConfig = com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration
                .newInstance(font);

        DefaultTerminalFactory factory = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .setTerminalEmulatorFontConfiguration(fontConfig)
                .setForceAWTOverSwing(true);

        this.terminal = (AWTTerminalFrame) factory.createTerminal();
        this.screen = new TerminalScreen(terminal);
        this.spriteLoader = new SpriteImageLoader();

        // Maximize window
        terminal.setExtendedState(java.awt.Frame.MAXIMIZED_BOTH);

        setupMouseListener();

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
    }

    private void setupMouseListener() {
        terminal.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                lastMouseEvent = e;
            }
        });
    }

    public MouseEvent pollMouseEvent() {
        MouseEvent event = lastMouseEvent;
        lastMouseEvent = null;
        return event;
    }

    // Get actual font cell width
    public int getFontWidth() {
        return 6; // Monospaced font size 10 ≈ 6px wide
    }

    // Get actual font cell height
    public int getFontHeight() {
        return 12; // Monospaced font size 10 ≈ 12px tall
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
            case "WHITE":
                return TextColor.ANSI.WHITE;
            case "BLACK":
                return TextColor.ANSI.BLACK;
            case "RED":
                return TextColor.ANSI.RED;
            case "GREEN":
                return TextColor.ANSI.GREEN;
            case "BLUE":
                return TextColor.ANSI.BLUE;
            case "YELLOW":
                return TextColor.ANSI.YELLOW;
            case "CYAN":
                return TextColor.ANSI.CYAN;
            case "MAGENTA":
                return TextColor.ANSI.MAGENTA;
            default:
                return TextColor.ANSI.WHITE;
        }
    }
}
